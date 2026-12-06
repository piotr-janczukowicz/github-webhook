package io.github.piotr_janczukowicz.github.webhook.secretscanningalert;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class SecretScanningAlertCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSecretScanningAlertAssignedEventIsCopied() {
        final GitHubWebhookSecretScanningAlertAssignedEvent fixture =
                SecretScanningAlertCatalogFixtures.webhookSecretScanningAlertAssignedEvent();

        assertThat(GitHubWebhookSecretScanningAlertAssignedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSecretScanningAlertCreatedEventIsCopied() {
        final GitHubWebhookSecretScanningAlertCreatedEvent fixture =
                SecretScanningAlertCatalogFixtures.webhookSecretScanningAlertCreatedEvent();

        assertThat(GitHubWebhookSecretScanningAlertCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSecretScanningAlertMetadataCreatedEventIsCopied() {
        final GitHubWebhookSecretScanningAlertMetadataCreatedEvent fixture =
                SecretScanningAlertCatalogFixtures.webhookSecretScanningAlertMetadataCreatedEvent();

        assertThat(GitHubWebhookSecretScanningAlertMetadataCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSecretScanningAlertMetadataRemovedEventIsCopied() {
        final GitHubWebhookSecretScanningAlertMetadataRemovedEvent fixture =
                SecretScanningAlertCatalogFixtures.webhookSecretScanningAlertMetadataRemovedEvent();

        assertThat(GitHubWebhookSecretScanningAlertMetadataRemovedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSecretScanningAlertPubliclyLeakedEventIsCopied() {
        final GitHubWebhookSecretScanningAlertPubliclyLeakedEvent fixture =
                SecretScanningAlertCatalogFixtures.webhookSecretScanningAlertPubliclyLeakedEvent();

        assertThat(GitHubWebhookSecretScanningAlertPubliclyLeakedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSecretScanningAlertReopenedEventIsCopied() {
        final GitHubWebhookSecretScanningAlertReopenedEvent fixture =
                SecretScanningAlertCatalogFixtures.webhookSecretScanningAlertReopenedEvent();

        assertThat(GitHubWebhookSecretScanningAlertReopenedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSecretScanningAlertResolvedEventIsCopied() {
        final GitHubWebhookSecretScanningAlertResolvedEvent fixture =
                SecretScanningAlertCatalogFixtures.webhookSecretScanningAlertResolvedEvent();

        assertThat(GitHubWebhookSecretScanningAlertResolvedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSecretScanningAlertUnassignedEventIsCopied() {
        final GitHubWebhookSecretScanningAlertUnassignedEvent fixture =
                SecretScanningAlertCatalogFixtures.webhookSecretScanningAlertUnassignedEvent();

        assertThat(GitHubWebhookSecretScanningAlertUnassignedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSecretScanningAlertValidatedEventIsCopied() {
        final GitHubWebhookSecretScanningAlertValidatedEvent fixture =
                SecretScanningAlertCatalogFixtures.webhookSecretScanningAlertValidatedEvent();

        assertThat(GitHubWebhookSecretScanningAlertValidatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
