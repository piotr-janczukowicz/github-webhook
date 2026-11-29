package io.github.piotr_janczukowicz.github.webhook.secretscanningalert;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookSecretScanningAlertValidatedEventTest {

    @Test
    void constructor_shouldRefuseNull_whenAlertIsNull() {
        final GitHubWebhookSecretScanningAlertValidatedEventBuilder builder =
                GitHubWebhookSecretScanningAlertValidatedEventBuilder.builder(
                                SecretScanningAlertCatalogFixtures.webhookSecretScanningAlertValidatedEvent())
                        .alert(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("alert");
    }

    @Test
    void constructor_shouldRefuseNull_whenRepositoryIsNull() {
        final GitHubWebhookSecretScanningAlertValidatedEventBuilder builder =
                GitHubWebhookSecretScanningAlertValidatedEventBuilder.builder(
                                SecretScanningAlertCatalogFixtures.webhookSecretScanningAlertValidatedEvent())
                        .repository(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("repository");
    }
}
