package io.github.piotr_janczukowicz.github.webhook;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.webhook.internal.HexSignature;
import io.github.piotr_janczukowicz.webhook.internal.Verdict;
import java.nio.charset.StandardCharsets;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Checks that a webhook delivery really comes from GitHub, using the {@code X-Hub-Signature-256} header.
 *
 * <p>GitHub signs the raw request body with the webhook secret (HMAC-SHA256) and sends {@code sha256=<hex>}. Verify
 * with the body exactly as received, before any parsing or re-serialization, because a single changed byte changes the
 * signature. The comparison takes the same time whatever the input, so it does not leak how much of a forged signature
 * was right.
 *
 * <p>A verifier holds one webhook secret: the key is prepared once, and each call only runs the HMAC. Build it once,
 * for example at start-up, and share it between threads; it is thread-safe.
 *
 * <pre>{@code
 * GitHubWebhookVerifier verifier = GitHubWebhookVerifier.of(secret);
 * if (!verifier.isValid(request::header, request.readBody())) {
 *     // answer 401 and do not process the delivery
 * }
 * }</pre>
 *
 * <p>The legacy SHA-1 header {@code X-Hub-Signature} is not supported. Use a long random secret: a webhook without a
 * secret cannot be verified at all.
 */
public final class GitHubWebhookVerifier {

    static final String SIGNATURE_HEADER = "X-Hub-Signature-256";

    private static final Logger LOG = LoggerFactory.getLogger(GitHubWebhookVerifier.class);
    private static final String PREFIX = "sha256=";

    private final HexSignature signature;

    private GitHubWebhookVerifier(final HexSignature signature) {
        this.signature = signature;
    }

    /**
     * Verifier for deliveries signed with {@code secret}.
     *
     * @param secret the webhook secret
     * @return the verifier
     * @throws NullPointerException if {@code secret} is {@code null}
     * @throws IllegalArgumentException if {@code secret} is empty
     */
    public static GitHubWebhookVerifier of(final String secret) {
        return new GitHubWebhookVerifier(
                HexSignature.of(PREFIX, requireNonNull(secret, "secret").getBytes(StandardCharsets.UTF_8)));
    }

    /**
     * Whether the delivery passes this check.
     *
     * @param header the value of a request header by its name, as GitHub documents it, or {@code null} when absent; the
     *     lookup decides whether names compare without regard to case
     * @param body the raw request body, exactly as received
     * @return {@code true} only for a well-formed {@code sha256=<hex>} header that is the signature of the body
     * @throws NullPointerException if an argument is {@code null}
     */
    public boolean isValid(final Function<String, @Nullable String> header, final byte[] body) {
        return verdict(header, body).isAccepted(LOG);
    }

    /**
     * The {@code X-Hub-Signature-256} header GitHub would send for a delivery: {@code sha256=<lowercase hex>}. Useful
     * to test a webhook receiver.
     *
     * @param body the request body
     * @return the signature header
     * @throws NullPointerException if {@code body} is {@code null}
     */
    public String sign(final byte[] body) {
        return signature.sign(body);
    }

    Verdict verdict(final Function<String, @Nullable String> header, final byte[] body) {
        requireNonNull(header, "header");
        return signature.verify(header.apply(SIGNATURE_HEADER), body);
    }
}
