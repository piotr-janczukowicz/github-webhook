package io.github.piotr_janczukowicz.github.webhook.secretscanningalertlocation;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class SecretScanningAlertLocationCatalogFixturesTest {

    @Test
    void webhookSecretScanningAlertLocationCreatedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSecretScanningAlertLocationCreatedEvent fixture =
                SecretScanningAlertLocationCatalogFixtures.webhookSecretScanningAlertLocationCreatedEvent();

        assertThat(GitHubWebhookSecretScanningAlertLocationCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSecretScanningAlertLocationCreatedLocation_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSecretScanningAlertLocationCreatedLocation fixture =
                SecretScanningAlertLocationCatalogFixtures.webhookSecretScanningAlertLocationCreatedLocation();

        assertThat(GitHubWebhookSecretScanningAlertLocationCreatedLocationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSecretScanningAlertLocationCreatedLocationDetails_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSecretScanningAlertLocationCreatedLocationDetails fixture =
                SecretScanningAlertLocationCatalogFixtures.webhookSecretScanningAlertLocationCreatedLocationDetails();

        assertThat(GitHubWebhookSecretScanningAlertLocationCreatedLocationDetailsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
