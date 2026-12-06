package io.github.piotr_janczukowicz.github.webhook;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.webhook.AbstractWebhookVerifierTest;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubWebhookVerifierTest extends AbstractWebhookVerifierTest<GitHubWebhookVerifier> {

    private static final String SECRET = "It's a Secret to Everybody";
    private static final byte[] BODY = "Hello, World!".getBytes(StandardCharsets.UTF_8);
    private static final String SIGNATURE = "sha256=757107ea0eb2509fc211221cce984b8a37570b6d7586c22c46f4379c8b043e17";

    private final GitHubWebhookVerifier verifier = GitHubWebhookVerifier.of(SECRET);

    @Override
    protected GitHubWebhookVerifier verifier() {
        return verifier;
    }

    @Override
    protected GitHubWebhookVerifier otherVerifier() {
        return GitHubWebhookVerifier.of("another secret");
    }

    @Override
    protected Map<String, String> headers() {
        return headers(SIGNATURE);
    }

    @Override
    protected byte[] body() {
        return BODY;
    }

    @Override
    protected boolean isValid(
            final GitHubWebhookVerifier verifier,
            final @Nullable Function<String, @Nullable String> header,
            final byte @Nullable [] body) {
        return verifier.isValid(header, body);
    }

    @Override
    protected void ofNullSecret() {
        GitHubWebhookVerifier.of(null);
    }

    @Override
    protected String secretName() {
        return "secret";
    }

    private static Map<String, String> headers(final String signature) {
        final Map<String, String> headers = new HashMap<>();
        headers.put(GitHubWebhookVerifier.SIGNATURE_HEADER, signature);
        return headers;
    }

    @Test
    void isValid_shouldRefuse_whenTheBodyWasChangedAfterItWasSigned() {
        final Map<String, String> headers = headers(SIGNATURE);
        final byte[] changed = "Hello, World?".getBytes(StandardCharsets.UTF_8);

        final boolean valid = verifier.isValid(headers::get, changed);

        assertThat(valid).isFalse();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "sha256=", "sha256=zz", "sha256=757107", "sha1=757107ea0eb2509fc211221cce984b8a"})
    void isValid_shouldRefuse_whenTheHeaderIsMalformed(final String header) {
        final Map<String, String> headers = headers(header);

        final boolean valid = verifier.isValid(headers::get, BODY);

        assertThat(valid).isFalse();
    }

    @Test
    void sign_shouldGiveTheSignatureGitHubSends_whenTheDeliveryIsSigned() {
        final String signature = verifier.sign(BODY);

        assertThat(signature).isEqualTo(SIGNATURE);
    }

    @Test
    void of_shouldRefuse_whenTheSecretIsEmpty() {
        final Throwable thrown = catchThrowable(() -> GitHubWebhookVerifier.of(""));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("secret");
    }
}
