package io.github.piotr_janczukowicz.github.webhook.secretscanningalertlocation;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class SecretScanningAlertLocationCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSecretScanningAlertLocationCreatedEventIsCopied() {
        final GitHubWebhookSecretScanningAlertLocationCreatedEvent fixture =
                SecretScanningAlertLocationCatalogFixtures.webhookSecretScanningAlertLocationCreatedEvent();

        assertThat(GitHubWebhookSecretScanningAlertLocationCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSecretScanningAlertLocationCreatedLocationIsCopied() {
        final GitHubWebhookSecretScanningAlertLocationCreatedLocation fixture =
                SecretScanningAlertLocationCatalogFixtures.webhookSecretScanningAlertLocationCreatedLocation();

        assertThat(GitHubWebhookSecretScanningAlertLocationCreatedLocationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSecretScanningAlertLocationCreatedLocationDetailsIsCopied() {
        final GitHubWebhookSecretScanningAlertLocationCreatedLocationDetails fixture =
                SecretScanningAlertLocationCatalogFixtures.webhookSecretScanningAlertLocationCreatedLocationDetails();

        assertThat(GitHubWebhookSecretScanningAlertLocationCreatedLocationDetailsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
