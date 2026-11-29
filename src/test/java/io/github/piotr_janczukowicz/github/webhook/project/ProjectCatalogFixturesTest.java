package io.github.piotr_janczukowicz.github.webhook.project;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ProjectCatalogFixturesTest {

    @Test
    void webhookProject_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProject fixture = ProjectCatalogFixtures.webhookProject();

        assertThat(GitHubWebhookProjectBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookProjectClosedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectClosedEvent fixture = ProjectCatalogFixtures.webhookProjectClosedEvent();

        assertThat(GitHubWebhookProjectClosedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookProjectCreatedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectCreatedEvent fixture = ProjectCatalogFixtures.webhookProjectCreatedEvent();

        assertThat(GitHubWebhookProjectCreatedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookProjectDeletedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectDeletedEvent fixture = ProjectCatalogFixtures.webhookProjectDeletedEvent();

        assertThat(GitHubWebhookProjectDeletedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookProjectEditedChanges_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectEditedChanges fixture = ProjectCatalogFixtures.webhookProjectEditedChanges();

        assertThat(GitHubWebhookProjectEditedChangesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookProjectEditedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectEditedEvent fixture = ProjectCatalogFixtures.webhookProjectEditedEvent();

        assertThat(GitHubWebhookProjectEditedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookProjectReopenedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectReopenedEvent fixture = ProjectCatalogFixtures.webhookProjectReopenedEvent();

        assertThat(GitHubWebhookProjectReopenedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
