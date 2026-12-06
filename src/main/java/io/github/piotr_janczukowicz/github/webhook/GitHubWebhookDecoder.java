package io.github.piotr_janczukowicz.github.webhook;

import io.github.piotr_janczukowicz.github.webhook.json.GitHubWebhookJsonMappers;
import io.github.piotr_janczukowicz.webhook.internal.DecodedDelivery;
import io.github.piotr_janczukowicz.webhook.internal.WebhookDecoding;
import io.github.piotr_janczukowicz.webhook.internal.WebhookVendor;
import org.jspecify.annotations.Nullable;
import org.slf4j.LoggerFactory;

/**
 * Turns a webhook delivery (the {@code X-GitHub-Event} header and the raw body) into a typed event.
 *
 * <p>The header picks the family of the event. In a family with a selector, the {@code action} of the body picks the
 * record. A new event, or a new selector value, that this library version does not know never fails: it decodes to
 * {@link GitHubWebhookUnknownEvent} or to the {@code ...UnknownEvent} of its family, which carry the body as a map. So
 * does a known event whose body does not fit its record, such as a required property that is missing or a value of
 * another JSON type than the record has. The record of such a fallback does not say that the event was known, so each
 * one is logged at {@code WARN} (event, selector and its value, the failing property and why, never the body) and
 * {@link #decodeDelivery} reports it in {@link GitHubWebhookDelivery#fallbackReason()}. Only a body that is empty,
 * larger than 25 MiB, the largest body this library accepts, not a JSON object, or over a JSON limit (such as the
 * nesting depth) throws {@link GitHubWebhookDecodeException}. The header is compared exactly: {@code Push} is not
 * {@code push}.
 *
 * <p>The decoder is thread-safe; build it once and share it.
 */
public final class GitHubWebhookDecoder {

    private final WebhookDecoding<GitHubWebhookEvent> decoding;

    private GitHubWebhookDecoder(final WebhookDecoding<GitHubWebhookEvent> decoding) {
        this.decoding = decoding;
    }

    /**
     * Creates a decoder.
     *
     * @return a decoder that shares the webhook mapper
     */
    public static GitHubWebhookDecoder create() {
        return new GitHubWebhookDecoder(decoding());
    }

    /**
     * Decodes one delivery.
     *
     * @param eventHeader value of the {@code X-GitHub-Event} header, or {@code null}
     * @param body the raw request body
     * @return the typed event, or an unknown event (also for a known event whose body does not fit its record, which is
     *     logged at {@code WARN})
     * @throws NullPointerException if {@code body} is {@code null}
     * @throws GitHubWebhookDecodeException if the body is empty, too large, not a JSON object, or over a JSON limit
     */
    public GitHubWebhookEvent decode(final @Nullable String eventHeader, final byte[] body) {
        return decoding.decode(eventHeader, body).event();
    }

    /**
     * Decodes one delivery and keeps its body next to the typed event, for a service that queues or forwards what it
     * received (the typed event alone drops unknown fields and the raw value of an unknown enum constant).
     *
     * @param eventHeader value of the {@code X-GitHub-Event} header, or {@code null}
     * @param body the raw request body
     * @return the typed event with the body as a map and no delivery id; {@link GitHubWebhookDelivery#fallbackReason()}
     *     tells why a known event was kept as an unknown one
     * @throws NullPointerException if {@code body} is {@code null}
     * @throws GitHubWebhookDecodeException if the body is empty, too large, not a JSON object, or over a JSON limit
     */
    public GitHubWebhookDelivery decodeDelivery(final @Nullable String eventHeader, final byte[] body) {
        final DecodedDelivery<GitHubWebhookEvent> decoded = decoding.decode(eventHeader, body);
        return new GitHubWebhookDelivery(
                eventHeader, null, decoded.event(), decoded.payload(), decoded.fallbackReason());
    }

    static WebhookDecoding<GitHubWebhookEvent> decoding() {
        final WebhookVendor<GitHubWebhookEvent> vendor = new WebhookVendor<>(
                GitHubWebhookUnknownEvent::new,
                GitHubWebhookDecodeException::new,
                LoggerFactory.getLogger(GitHubWebhookDecoder.class));
        return new WebhookDecoding<>(
                GitHubWebhookJsonMappers.defaults(),
                GitHubWebhookFamilies.BY_EVENT,
                vendor,
                WebhookDecoding.MAX_BODY_BYTES);
    }
}
