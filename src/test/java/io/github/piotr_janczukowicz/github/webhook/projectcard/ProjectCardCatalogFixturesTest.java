package io.github.piotr_janczukowicz.github.webhook.projectcard;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ProjectCardCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectCardIsCopied() {
        final GitHubWebhookProjectCard fixture = ProjectCardCatalogFixtures.webhookProjectCard();

        assertThat(GitHubWebhookProjectCardBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectCardConvertedChangesIsCopied() {
        final GitHubWebhookProjectCardConvertedChanges fixture =
                ProjectCardCatalogFixtures.webhookProjectCardConvertedChanges();

        assertThat(GitHubWebhookProjectCardConvertedChangesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectCardConvertedEventIsCopied() {
        final GitHubWebhookProjectCardConvertedEvent fixture =
                ProjectCardCatalogFixtures.webhookProjectCardConvertedEvent();

        assertThat(GitHubWebhookProjectCardConvertedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectCardCreatedEventIsCopied() {
        final GitHubWebhookProjectCardCreatedEvent fixture =
                ProjectCardCatalogFixtures.webhookProjectCardCreatedEvent();

        assertThat(GitHubWebhookProjectCardCreatedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectCardDeletedEventIsCopied() {
        final GitHubWebhookProjectCardDeletedEvent fixture =
                ProjectCardCatalogFixtures.webhookProjectCardDeletedEvent();

        assertThat(GitHubWebhookProjectCardDeletedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectCardDeletedProjectCardIsCopied() {
        final GitHubWebhookProjectCardDeletedProjectCard fixture =
                ProjectCardCatalogFixtures.webhookProjectCardDeletedProjectCard();

        assertThat(GitHubWebhookProjectCardDeletedProjectCardBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectCardEditedChangesIsCopied() {
        final GitHubWebhookProjectCardEditedChanges fixture =
                ProjectCardCatalogFixtures.webhookProjectCardEditedChanges();

        assertThat(GitHubWebhookProjectCardEditedChangesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectCardEditedEventIsCopied() {
        final GitHubWebhookProjectCardEditedEvent fixture = ProjectCardCatalogFixtures.webhookProjectCardEditedEvent();

        assertThat(GitHubWebhookProjectCardEditedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectCardMovedChangesIsCopied() {
        final GitHubWebhookProjectCardMovedChanges fixture =
                ProjectCardCatalogFixtures.webhookProjectCardMovedChanges();

        assertThat(GitHubWebhookProjectCardMovedChangesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectCardMovedChangesColumnIdIsCopied() {
        final GitHubWebhookProjectCardMovedChangesColumnId fixture =
                ProjectCardCatalogFixtures.webhookProjectCardMovedChangesColumnId();

        assertThat(GitHubWebhookProjectCardMovedChangesColumnIdBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectCardMovedEventIsCopied() {
        final GitHubWebhookProjectCardMovedEvent fixture = ProjectCardCatalogFixtures.webhookProjectCardMovedEvent();

        assertThat(GitHubWebhookProjectCardMovedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectCardMovedProjectCardIsCopied() {
        final GitHubWebhookProjectCardMovedProjectCard fixture =
                ProjectCardCatalogFixtures.webhookProjectCardMovedProjectCard();

        assertThat(GitHubWebhookProjectCardMovedProjectCardBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
