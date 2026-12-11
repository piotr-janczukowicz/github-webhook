package io.github.piotr_janczukowicz.github.webhook.secretscanningcustompattern;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookSecretScanningCustomPatternDryRunResultTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubWebhookSecretScanningCustomPatternDryRunResultBuilder builder =
                GitHubWebhookSecretScanningCustomPatternDryRunResultBuilder.builder(
                                SecretScanningCustomPatternCatalogFixtures
                                        .webhookSecretScanningCustomPatternDryRunResult())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenStatusIsNull() {
        final GitHubWebhookSecretScanningCustomPatternDryRunResultBuilder builder =
                GitHubWebhookSecretScanningCustomPatternDryRunResultBuilder.builder(
                                SecretScanningCustomPatternCatalogFixtures
                                        .webhookSecretScanningCustomPatternDryRunResult())
                        .status(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("status");
    }
}
