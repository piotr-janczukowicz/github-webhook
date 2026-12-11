package io.github.piotr_janczukowicz.github.webhook.secretscanningcustompattern;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookSecretScanningCustomPatternBulkDryRunCompletedEventTest {

    @Test
    void constructor_shouldRefuseNull_whenDryRunIsNull() {
        final GitHubWebhookSecretScanningCustomPatternBulkDryRunCompletedEventBuilder builder =
                GitHubWebhookSecretScanningCustomPatternBulkDryRunCompletedEventBuilder.builder(
                                SecretScanningCustomPatternCatalogFixtures
                                        .webhookSecretScanningCustomPatternBulkDryRunCompletedEvent())
                        .dryRun(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("dryRun");
    }

    @Test
    void constructor_shouldRefuseNull_whenSenderIsNull() {
        final GitHubWebhookSecretScanningCustomPatternBulkDryRunCompletedEventBuilder builder =
                GitHubWebhookSecretScanningCustomPatternBulkDryRunCompletedEventBuilder.builder(
                                SecretScanningCustomPatternCatalogFixtures
                                        .webhookSecretScanningCustomPatternBulkDryRunCompletedEvent())
                        .sender(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("sender");
    }
}
