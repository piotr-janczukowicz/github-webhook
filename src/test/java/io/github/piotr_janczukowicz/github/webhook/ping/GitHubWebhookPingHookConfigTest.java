package io.github.piotr_janczukowicz.github.webhook.ping;

import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookPingHookConfigTest {

    @Test
    void toString_shouldMaskTheValue_whenSecretIsACredential() {
        final GitHubWebhookPingHookConfig value = GitHubWebhookPingHookConfigBuilder.builder(
                        PingCatalogFixtures.webhookPingHookConfig())
                .secret("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("secret=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.secret()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
