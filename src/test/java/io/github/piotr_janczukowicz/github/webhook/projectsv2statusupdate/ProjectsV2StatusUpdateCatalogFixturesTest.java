package io.github.piotr_janczukowicz.github.webhook.projectsv2statusupdate;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ProjectsV2StatusUpdateCatalogFixturesTest {

    @Test
    void webhookProjectsV2StatusUpdateCreatedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectsV2StatusUpdateCreatedEvent fixture =
                ProjectsV2StatusUpdateCatalogFixtures.webhookProjectsV2StatusUpdateCreatedEvent();

        assertThat(GitHubWebhookProjectsV2StatusUpdateCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookProjectsV2StatusUpdateDeletedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectsV2StatusUpdateDeletedEvent fixture =
                ProjectsV2StatusUpdateCatalogFixtures.webhookProjectsV2StatusUpdateDeletedEvent();

        assertThat(GitHubWebhookProjectsV2StatusUpdateDeletedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookProjectsV2StatusUpdateEditedChanges_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectsV2StatusUpdateEditedChanges fixture =
                ProjectsV2StatusUpdateCatalogFixtures.webhookProjectsV2StatusUpdateEditedChanges();

        assertThat(GitHubWebhookProjectsV2StatusUpdateEditedChangesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookProjectsV2StatusUpdateEditedChangesStartDate_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectsV2StatusUpdateEditedChangesStartDate fixture =
                ProjectsV2StatusUpdateCatalogFixtures.webhookProjectsV2StatusUpdateEditedChangesStartDate();

        assertThat(GitHubWebhookProjectsV2StatusUpdateEditedChangesStartDateBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookProjectsV2StatusUpdateEditedChangesStatus_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectsV2StatusUpdateEditedChangesStatus fixture =
                ProjectsV2StatusUpdateCatalogFixtures.webhookProjectsV2StatusUpdateEditedChangesStatus();

        assertThat(GitHubWebhookProjectsV2StatusUpdateEditedChangesStatusBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookProjectsV2StatusUpdateEditedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectsV2StatusUpdateEditedEvent fixture =
                ProjectsV2StatusUpdateCatalogFixtures.webhookProjectsV2StatusUpdateEditedEvent();

        assertThat(GitHubWebhookProjectsV2StatusUpdateEditedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
