package io.github.piotr_janczukowicz.github.webhook.team;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class TeamCatalogFixturesTest {

    @Test
    void webhookRepository_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepository fixture = TeamCatalogFixtures.webhookRepository();

        assertThat(GitHubWebhookRepositoryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookTeam_shouldEqualItsBuilderCopy() {
        final GitHubWebhookTeam fixture = TeamCatalogFixtures.webhookTeam();

        assertThat(GitHubWebhookTeamBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookTeamAddedToRepositoryEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookTeamAddedToRepositoryEvent fixture = TeamCatalogFixtures.webhookTeamAddedToRepositoryEvent();

        assertThat(GitHubWebhookTeamAddedToRepositoryEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookTeamCreatedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookTeamCreatedEvent fixture = TeamCatalogFixtures.webhookTeamCreatedEvent();

        assertThat(GitHubWebhookTeamCreatedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookTeamDeletedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookTeamDeletedEvent fixture = TeamCatalogFixtures.webhookTeamDeletedEvent();

        assertThat(GitHubWebhookTeamDeletedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookTeamEditedChanges_shouldEqualItsBuilderCopy() {
        final GitHubWebhookTeamEditedChanges fixture = TeamCatalogFixtures.webhookTeamEditedChanges();

        assertThat(GitHubWebhookTeamEditedChangesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookTeamEditedChangesRepository_shouldEqualItsBuilderCopy() {
        final GitHubWebhookTeamEditedChangesRepository fixture =
                TeamCatalogFixtures.webhookTeamEditedChangesRepository();

        assertThat(GitHubWebhookTeamEditedChangesRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookTeamEditedChangesRepositoryPermissions_shouldEqualItsBuilderCopy() {
        final GitHubWebhookTeamEditedChangesRepositoryPermissions fixture =
                TeamCatalogFixtures.webhookTeamEditedChangesRepositoryPermissions();

        assertThat(GitHubWebhookTeamEditedChangesRepositoryPermissionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookTeamEditedChangesRepositoryPermissionsFrom_shouldEqualItsBuilderCopy() {
        final GitHubWebhookTeamEditedChangesRepositoryPermissionsFrom fixture =
                TeamCatalogFixtures.webhookTeamEditedChangesRepositoryPermissionsFrom();

        assertThat(GitHubWebhookTeamEditedChangesRepositoryPermissionsFromBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookTeamEditedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookTeamEditedEvent fixture = TeamCatalogFixtures.webhookTeamEditedEvent();

        assertThat(GitHubWebhookTeamEditedEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookTeamParent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookTeamParent fixture = TeamCatalogFixtures.webhookTeamParent();

        assertThat(GitHubWebhookTeamParentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookTeamRemovedFromRepositoryEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookTeamRemovedFromRepositoryEvent fixture =
                TeamCatalogFixtures.webhookTeamRemovedFromRepositoryEvent();

        assertThat(GitHubWebhookTeamRemovedFromRepositoryEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
