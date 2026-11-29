package io.github.piotr_janczukowicz.github.webhook.projectcard;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ProjectCardCatalogFixturesTest {

    @Test
    void webhookProjectCard_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectCard fixture = ProjectCardCatalogFixtures.webhookProjectCard();

        assertThat(GitHubWebhookProjectCardBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookProjectCardConvertedChanges_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectCardConvertedChanges fixture =
                ProjectCardCatalogFixtures.webhookProjectCardConvertedChanges();

        assertThat(GitHubWebhookProjectCardConvertedChangesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookProjectCardConvertedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectCardConvertedEvent fixture =
                ProjectCardCatalogFixtures.webhookProjectCardConvertedEvent();

        assertThat(GitHubWebhookProjectCardConvertedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookProjectCardCreatedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectCardCreatedEvent fixture =
                ProjectCardCatalogFixtures.webhookProjectCardCreatedEvent();

        assertThat(GitHubWebhookProjectCardCreatedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookProjectCardDeletedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectCardDeletedEvent fixture =
                ProjectCardCatalogFixtures.webhookProjectCardDeletedEvent();

        assertThat(GitHubWebhookProjectCardDeletedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookProjectCardDeletedProjectCard_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectCardDeletedProjectCard fixture =
                ProjectCardCatalogFixtures.webhookProjectCardDeletedProjectCard();

        assertThat(GitHubWebhookProjectCardDeletedProjectCardBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookProjectCardEditedChanges_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectCardEditedChanges fixture =
                ProjectCardCatalogFixtures.webhookProjectCardEditedChanges();

        assertThat(GitHubWebhookProjectCardEditedChangesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookProjectCardEditedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectCardEditedEvent fixture = ProjectCardCatalogFixtures.webhookProjectCardEditedEvent();

        assertThat(GitHubWebhookProjectCardEditedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookProjectCardMovedChanges_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectCardMovedChanges fixture =
                ProjectCardCatalogFixtures.webhookProjectCardMovedChanges();

        assertThat(GitHubWebhookProjectCardMovedChangesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookProjectCardMovedChangesColumnId_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectCardMovedChangesColumnId fixture =
                ProjectCardCatalogFixtures.webhookProjectCardMovedChangesColumnId();

        assertThat(GitHubWebhookProjectCardMovedChangesColumnIdBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookProjectCardMovedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectCardMovedEvent fixture = ProjectCardCatalogFixtures.webhookProjectCardMovedEvent();

        assertThat(GitHubWebhookProjectCardMovedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookProjectCardMovedProjectCard_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectCardMovedProjectCard fixture =
                ProjectCardCatalogFixtures.webhookProjectCardMovedProjectCard();

        assertThat(GitHubWebhookProjectCardMovedProjectCardBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
