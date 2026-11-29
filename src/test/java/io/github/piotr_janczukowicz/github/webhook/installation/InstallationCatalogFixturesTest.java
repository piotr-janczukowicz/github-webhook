package io.github.piotr_janczukowicz.github.webhook.installation;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class InstallationCatalogFixturesTest {

    @Test
    void webhookInstallationCreatedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookInstallationCreatedEvent fixture =
                InstallationCatalogFixtures.webhookInstallationCreatedEvent();

        assertThat(GitHubWebhookInstallationCreatedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookInstallationDeletedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookInstallationDeletedEvent fixture =
                InstallationCatalogFixtures.webhookInstallationDeletedEvent();

        assertThat(GitHubWebhookInstallationDeletedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookInstallationNewPermissionsAcceptedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookInstallationNewPermissionsAcceptedEvent fixture =
                InstallationCatalogFixtures.webhookInstallationNewPermissionsAcceptedEvent();

        assertThat(GitHubWebhookInstallationNewPermissionsAcceptedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookInstallationSuspendEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookInstallationSuspendEvent fixture =
                InstallationCatalogFixtures.webhookInstallationSuspendEvent();

        assertThat(GitHubWebhookInstallationSuspendEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookInstallationUnsuspendEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookInstallationUnsuspendEvent fixture =
                InstallationCatalogFixtures.webhookInstallationUnsuspendEvent();

        assertThat(GitHubWebhookInstallationUnsuspendEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
