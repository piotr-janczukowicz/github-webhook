package io.github.piotr_janczukowicz.github.webhook.team;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class TeamCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryIsCopied() {
        final GitHubWebhookRepository fixture = TeamCatalogFixtures.webhookRepository();

        assertThat(GitHubWebhookRepositoryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookTeamIsCopied() {
        final GitHubWebhookTeam fixture = TeamCatalogFixtures.webhookTeam();

        assertThat(GitHubWebhookTeamBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookTeamAddedToRepositoryEventIsCopied() {
        final GitHubWebhookTeamAddedToRepositoryEvent fixture = TeamCatalogFixtures.webhookTeamAddedToRepositoryEvent();

        assertThat(GitHubWebhookTeamAddedToRepositoryEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookTeamCreatedEventIsCopied() {
        final GitHubWebhookTeamCreatedEvent fixture = TeamCatalogFixtures.webhookTeamCreatedEvent();

        assertThat(GitHubWebhookTeamCreatedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookTeamDeletedEventIsCopied() {
        final GitHubWebhookTeamDeletedEvent fixture = TeamCatalogFixtures.webhookTeamDeletedEvent();

        assertThat(GitHubWebhookTeamDeletedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookTeamEditedChangesIsCopied() {
        final GitHubWebhookTeamEditedChanges fixture = TeamCatalogFixtures.webhookTeamEditedChanges();

        assertThat(GitHubWebhookTeamEditedChangesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookTeamEditedChangesRepositoryIsCopied() {
        final GitHubWebhookTeamEditedChangesRepository fixture =
                TeamCatalogFixtures.webhookTeamEditedChangesRepository();

        assertThat(GitHubWebhookTeamEditedChangesRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookTeamEditedChangesRepositoryPermissionsIsCopied() {
        final GitHubWebhookTeamEditedChangesRepositoryPermissions fixture =
                TeamCatalogFixtures.webhookTeamEditedChangesRepositoryPermissions();

        assertThat(GitHubWebhookTeamEditedChangesRepositoryPermissionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookTeamEditedChangesRepositoryPermissionsFromIsCopied() {
        final GitHubWebhookTeamEditedChangesRepositoryPermissionsFrom fixture =
                TeamCatalogFixtures.webhookTeamEditedChangesRepositoryPermissionsFrom();

        assertThat(GitHubWebhookTeamEditedChangesRepositoryPermissionsFromBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookTeamEditedEventIsCopied() {
        final GitHubWebhookTeamEditedEvent fixture = TeamCatalogFixtures.webhookTeamEditedEvent();

        assertThat(GitHubWebhookTeamEditedEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookTeamParentIsCopied() {
        final GitHubWebhookTeamParent fixture = TeamCatalogFixtures.webhookTeamParent();

        assertThat(GitHubWebhookTeamParentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookTeamRemovedFromRepositoryEventIsCopied() {
        final GitHubWebhookTeamRemovedFromRepositoryEvent fixture =
                TeamCatalogFixtures.webhookTeamRemovedFromRepositoryEvent();

        assertThat(GitHubWebhookTeamRemovedFromRepositoryEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
