package io.github.piotr_janczukowicz.github.webhook;

import io.github.piotr_janczukowicz.webhook.internal.DecodedDelivery;
import io.github.piotr_janczukowicz.webhook.internal.WebhookDecoding;
import io.github.piotr_janczukowicz.webhook.internal.WebhookReceiving;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Receives a GitHub webhook delivery: checks the signature against the raw body, then decodes it. A delivery that fails
 * the check is never parsed, and a body above 25 MiB is refused before any check.
 *
 * <pre>{@code
 * GitHubWebhookReceiver receiver = GitHubWebhookReceiver.of(secret);
 * GitHubWebhookEvent event = receiver.receive(request::header, request.readBody());
 * }</pre>
 *
 * <p>The signature covers the body only. The event header and the delivery id are not signed and a delivery carries no
 * time, so a captured delivery stays valid for as long as its secret does: a delivery resent with another id or event
 * header passes, and an id that was seen before is no proof that the delivery is a repeat. Rotate the secret if a
 * delivery leaks.
 *
 * <p>The receiver is thread-safe; build it once and share it.
 */
public final class GitHubWebhookReceiver {

    /**
     * The largest body, in bytes, that the receiver accepts; a larger one fails with a
     * {@link GitHubWebhookDecodeException} before any check. The methods take the whole body as an array, so the limit
     * protects memory only when the server stops reading the request at it: read at most {@code MAX_BODY_BYTES + 1}
     * bytes, and answer 413 or 400 when the body is longer than {@code MAX_BODY_BYTES}.
     */
    public static final int MAX_BODY_BYTES = WebhookDecoding.MAX_BODY_BYTES;

    static final String EVENT_HEADER = "X-GitHub-Event";
    static final String DELIVERY_HEADER = "X-GitHub-Delivery";

    private static final List<String> DELIVERY_ID_HEADERS = List.of(DELIVERY_HEADER);
    private static final Logger LOG = LoggerFactory.getLogger(GitHubWebhookReceiver.class);

    private final WebhookReceiving<GitHubWebhookVerifier, GitHubWebhookEvent> receiving;

    private GitHubWebhookReceiver(final List<GitHubWebhookVerifier> verifiers) {
        this.receiving = new WebhookReceiving<>(
                GitHubWebhookDecoder.decoding(),
                EVENT_HEADER,
                DELIVERY_ID_HEADERS,
                verifiers,
                GitHubWebhookVerifier::verdict,
                GitHubWebhookAuthenticationException::new,
                LOG);
    }

    /**
     * A receiver that requires the {@code X-Hub-Signature-256} of a secret.
     *
     * @param secret the webhook secret
     * @return the receiver
     * @throws NullPointerException if {@code secret} is {@code null}
     * @throws IllegalArgumentException if {@code secret} is empty
     */
    public static GitHubWebhookReceiver of(final String secret) {
        return new GitHubWebhookReceiver(List.of(GitHubWebhookVerifier.of(secret)));
    }

    /**
     * A receiver that accepts a delivery any of the verifiers accepts: to rotate a secret, with the verifiers of the
     * new and the old one until GitHub sends only the new one. List the verifier that most deliveries match first: the
     * verifiers are asked in order, and the first that accepts ends the check. A verifier that throws counts as a
     * refusal.
     *
     * @param verifiers the verifiers, at least one; the list is copied
     * @return the receiver
     * @throws NullPointerException if {@code verifiers} or one of them is {@code null}
     * @throws IllegalArgumentException if {@code verifiers} is empty
     */
    public static GitHubWebhookReceiver of(final List<GitHubWebhookVerifier> verifiers) {
        return new GitHubWebhookReceiver(verifiers);
    }

    /**
     * Verifies and decodes one delivery.
     *
     * @param header the value of a request header by its name, as GitHub documents it, or {@code null} when absent; the
     *     lookup decides whether names compare without regard to case
     * @param body the raw request body, exactly as received
     * @return the typed event, or an unknown event
     * @throws NullPointerException if an argument is {@code null}
     * @throws GitHubWebhookAuthenticationException if no verifier accepts the delivery
     * @throws GitHubWebhookDecodeException if the body is above 25 MiB, which is refused before any check, or cannot be
     *     decoded
     */
    public GitHubWebhookEvent receive(final Function<String, @Nullable String> header, final byte[] body) {
        return receiving.receive(header, body).event();
    }

    /**
     * Reads one delivery from {@code body}, then verifies and decodes it as {@link #receive(Function, byte[])} does.
     * The read stops at the first byte above 25 MiB, so a sender cannot make the receiver hold a larger body in memory;
     * pass the request stream here instead of reading it first.
     *
     * @param header the value of a request header by its name, or {@code null} when absent
     * @param body the raw request body; read to its end and not closed
     * @return the typed event, or an unknown event
     * @throws NullPointerException if an argument is {@code null}
     * @throws IOException if reading the body fails
     * @throws GitHubWebhookAuthenticationException if no verifier accepts the delivery
     * @throws GitHubWebhookDecodeException if the body is above 25 MiB, which is refused before any check, or cannot be
     *     decoded
     */
    public GitHubWebhookEvent receive(final Function<String, @Nullable String> header, final InputStream body)
            throws IOException {
        return receiving.receive(header, body).event();
    }

    /**
     * Verifies and decodes one delivery, and keeps its body and its id next to the typed event. The id is not covered
     * by the signature: see {@link GitHubWebhookDelivery#deliveryId()}.
     *
     * @param header the value of a request header by its name, as GitHub documents it, or {@code null} when absent; the
     *     lookup decides whether names compare without regard to case
     * @param body the raw request body, exactly as received
     * @return the typed event with the body as a map
     * @throws NullPointerException if an argument is {@code null}
     * @throws GitHubWebhookAuthenticationException if no verifier accepts the delivery
     * @throws GitHubWebhookDecodeException if the body is above 25 MiB, which is refused before any check, or cannot be
     *     decoded
     */
    public GitHubWebhookDelivery receiveDelivery(final Function<String, @Nullable String> header, final byte[] body) {
        return delivery(header, receiving.receive(header, body));
    }

    /**
     * Reads one delivery from {@code body} as {@link #receive(Function, InputStream)} does, and keeps its body and its
     * id next to the typed event as {@link #receiveDelivery(Function, byte[])} does.
     *
     * @param header the value of a request header by its name, or {@code null} when absent
     * @param body the raw request body; read to its end and not closed
     * @return the typed event with the body as a map
     * @throws NullPointerException if an argument is {@code null}
     * @throws IOException if reading the body fails
     * @throws GitHubWebhookAuthenticationException if no verifier accepts the delivery
     * @throws GitHubWebhookDecodeException if the body is above 25 MiB, which is refused before any check, or cannot be
     *     decoded
     */
    public GitHubWebhookDelivery receiveDelivery(
            final Function<String, @Nullable String> header, final InputStream body) throws IOException {
        return delivery(header, receiving.receive(header, body));
    }

    private GitHubWebhookDelivery delivery(
            final Function<String, @Nullable String> header, final DecodedDelivery<GitHubWebhookEvent> decoded) {
        return new GitHubWebhookDelivery(
                decoded.eventName(),
                receiving.deliveryId(header),
                decoded.event(),
                decoded.payload(),
                decoded.fallbackReason());
    }
}
