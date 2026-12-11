package io.github.piotr_janczukowicz.github.webhook.secretscanningcustompattern;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class SecretScanningCustomPatternCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSecretScanningCustomPatternBulkDryRunCompletedEventIsCopied() {
        final GitHubWebhookSecretScanningCustomPatternBulkDryRunCompletedEvent fixture =
                SecretScanningCustomPatternCatalogFixtures.webhookSecretScanningCustomPatternBulkDryRunCompletedEvent();

        assertThat(GitHubWebhookSecretScanningCustomPatternBulkDryRunCompletedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSecretScanningCustomPatternBulkDryRunStatusIsCopied() {
        final GitHubWebhookSecretScanningCustomPatternBulkDryRunStatus fixture =
                SecretScanningCustomPatternCatalogFixtures.webhookSecretScanningCustomPatternBulkDryRunStatus();

        assertThat(GitHubWebhookSecretScanningCustomPatternBulkDryRunStatusBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSecretScanningCustomPatternDryRunResultIsCopied() {
        final GitHubWebhookSecretScanningCustomPatternDryRunResult fixture =
                SecretScanningCustomPatternCatalogFixtures.webhookSecretScanningCustomPatternDryRunResult();

        assertThat(GitHubWebhookSecretScanningCustomPatternDryRunResultBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
