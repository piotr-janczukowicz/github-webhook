package io.github.piotr_janczukowicz.github.webhook.secretscanningalert;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class SecretScanningAlertCatalogFixturesTest {

    @Test
    void webhookSecretScanningAlertAssignedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSecretScanningAlertAssignedEvent fixture =
                SecretScanningAlertCatalogFixtures.webhookSecretScanningAlertAssignedEvent();

        assertThat(GitHubWebhookSecretScanningAlertAssignedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSecretScanningAlertCreatedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSecretScanningAlertCreatedEvent fixture =
                SecretScanningAlertCatalogFixtures.webhookSecretScanningAlertCreatedEvent();

        assertThat(GitHubWebhookSecretScanningAlertCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSecretScanningAlertMetadataCreatedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSecretScanningAlertMetadataCreatedEvent fixture =
                SecretScanningAlertCatalogFixtures.webhookSecretScanningAlertMetadataCreatedEvent();

        assertThat(GitHubWebhookSecretScanningAlertMetadataCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSecretScanningAlertMetadataRemovedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSecretScanningAlertMetadataRemovedEvent fixture =
                SecretScanningAlertCatalogFixtures.webhookSecretScanningAlertMetadataRemovedEvent();

        assertThat(GitHubWebhookSecretScanningAlertMetadataRemovedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSecretScanningAlertPubliclyLeakedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSecretScanningAlertPubliclyLeakedEvent fixture =
                SecretScanningAlertCatalogFixtures.webhookSecretScanningAlertPubliclyLeakedEvent();

        assertThat(GitHubWebhookSecretScanningAlertPubliclyLeakedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSecretScanningAlertReopenedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSecretScanningAlertReopenedEvent fixture =
                SecretScanningAlertCatalogFixtures.webhookSecretScanningAlertReopenedEvent();

        assertThat(GitHubWebhookSecretScanningAlertReopenedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSecretScanningAlertResolvedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSecretScanningAlertResolvedEvent fixture =
                SecretScanningAlertCatalogFixtures.webhookSecretScanningAlertResolvedEvent();

        assertThat(GitHubWebhookSecretScanningAlertResolvedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSecretScanningAlertUnassignedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSecretScanningAlertUnassignedEvent fixture =
                SecretScanningAlertCatalogFixtures.webhookSecretScanningAlertUnassignedEvent();

        assertThat(GitHubWebhookSecretScanningAlertUnassignedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSecretScanningAlertValidatedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSecretScanningAlertValidatedEvent fixture =
                SecretScanningAlertCatalogFixtures.webhookSecretScanningAlertValidatedEvent();

        assertThat(GitHubWebhookSecretScanningAlertValidatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
