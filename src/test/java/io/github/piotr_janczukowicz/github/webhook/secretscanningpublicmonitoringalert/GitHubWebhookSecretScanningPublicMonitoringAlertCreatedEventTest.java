package io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookSecretScanningPublicMonitoringAlertCreatedEventTest {

    @Test
    void constructor_shouldRefuseNull_whenAlertIsNull() {
        final GitHubWebhookSecretScanningPublicMonitoringAlertCreatedEventBuilder builder =
                GitHubWebhookSecretScanningPublicMonitoringAlertCreatedEventBuilder.builder(
                                SecretScanningPublicMonitoringAlertCatalogFixtures
                                        .webhookSecretScanningPublicMonitoringAlertCreatedEvent())
                        .alert(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("alert");
    }

    @Test
    void constructor_shouldRefuseNull_whenEnterpriseIsNull() {
        final GitHubWebhookSecretScanningPublicMonitoringAlertCreatedEventBuilder builder =
                GitHubWebhookSecretScanningPublicMonitoringAlertCreatedEventBuilder.builder(
                                SecretScanningPublicMonitoringAlertCatalogFixtures
                                        .webhookSecretScanningPublicMonitoringAlertCreatedEvent())
                        .enterprise(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("enterprise");
    }
}
