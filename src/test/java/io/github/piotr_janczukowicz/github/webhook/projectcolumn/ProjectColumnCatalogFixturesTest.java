package io.github.piotr_janczukowicz.github.webhook.projectcolumn;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ProjectColumnCatalogFixturesTest {

    @Test
    void webhookProjectColumn_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectColumn fixture = ProjectColumnCatalogFixtures.webhookProjectColumn();

        assertThat(GitHubWebhookProjectColumnBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookProjectColumnCreatedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectColumnCreatedEvent fixture =
                ProjectColumnCatalogFixtures.webhookProjectColumnCreatedEvent();

        assertThat(GitHubWebhookProjectColumnCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookProjectColumnDeletedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectColumnDeletedEvent fixture =
                ProjectColumnCatalogFixtures.webhookProjectColumnDeletedEvent();

        assertThat(GitHubWebhookProjectColumnDeletedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookProjectColumnEditedChanges_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectColumnEditedChanges fixture =
                ProjectColumnCatalogFixtures.webhookProjectColumnEditedChanges();

        assertThat(GitHubWebhookProjectColumnEditedChangesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookProjectColumnEditedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectColumnEditedEvent fixture =
                ProjectColumnCatalogFixtures.webhookProjectColumnEditedEvent();

        assertThat(GitHubWebhookProjectColumnEditedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookProjectColumnMovedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectColumnMovedEvent fixture =
                ProjectColumnCatalogFixtures.webhookProjectColumnMovedEvent();

        assertThat(GitHubWebhookProjectColumnMovedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
