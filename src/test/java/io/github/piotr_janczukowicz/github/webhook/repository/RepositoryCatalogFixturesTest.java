package io.github.piotr_janczukowicz.github.webhook.repository;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class RepositoryCatalogFixturesTest {

    @Test
    void webhookOrganization_shouldEqualItsBuilderCopy() {
        final GitHubWebhookOrganization fixture = RepositoryCatalogFixtures.webhookOrganization();

        assertThat(GitHubWebhookOrganizationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookRepositoryAnonymousAccessDisabledEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryAnonymousAccessDisabledEvent fixture =
                RepositoryCatalogFixtures.webhookRepositoryAnonymousAccessDisabledEvent();

        assertThat(GitHubWebhookRepositoryAnonymousAccessDisabledEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRepositoryAnonymousAccessEnabledEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryAnonymousAccessEnabledEvent fixture =
                RepositoryCatalogFixtures.webhookRepositoryAnonymousAccessEnabledEvent();

        assertThat(GitHubWebhookRepositoryAnonymousAccessEnabledEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRepositoryArchivedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryArchivedEvent fixture = RepositoryCatalogFixtures.webhookRepositoryArchivedEvent();

        assertThat(GitHubWebhookRepositoryArchivedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRepositoryCreatedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryCreatedEvent fixture = RepositoryCatalogFixtures.webhookRepositoryCreatedEvent();

        assertThat(GitHubWebhookRepositoryCreatedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRepositoryDeletedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryDeletedEvent fixture = RepositoryCatalogFixtures.webhookRepositoryDeletedEvent();

        assertThat(GitHubWebhookRepositoryDeletedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRepositoryEditedChanges_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryEditedChanges fixture = RepositoryCatalogFixtures.webhookRepositoryEditedChanges();

        assertThat(GitHubWebhookRepositoryEditedChangesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRepositoryEditedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryEditedEvent fixture = RepositoryCatalogFixtures.webhookRepositoryEditedEvent();

        assertThat(GitHubWebhookRepositoryEditedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRepositoryPrivatizedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryPrivatizedEvent fixture =
                RepositoryCatalogFixtures.webhookRepositoryPrivatizedEvent();

        assertThat(GitHubWebhookRepositoryPrivatizedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRepositoryPublicizedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryPublicizedEvent fixture =
                RepositoryCatalogFixtures.webhookRepositoryPublicizedEvent();

        assertThat(GitHubWebhookRepositoryPublicizedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRepositoryRenamedChanges_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryRenamedChanges fixture =
                RepositoryCatalogFixtures.webhookRepositoryRenamedChanges();

        assertThat(GitHubWebhookRepositoryRenamedChangesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRepositoryRenamedChangesRepository_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryRenamedChangesRepository fixture =
                RepositoryCatalogFixtures.webhookRepositoryRenamedChangesRepository();

        assertThat(GitHubWebhookRepositoryRenamedChangesRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRepositoryRenamedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryRenamedEvent fixture = RepositoryCatalogFixtures.webhookRepositoryRenamedEvent();

        assertThat(GitHubWebhookRepositoryRenamedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRepositoryTransferredChanges_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryTransferredChanges fixture =
                RepositoryCatalogFixtures.webhookRepositoryTransferredChanges();

        assertThat(GitHubWebhookRepositoryTransferredChangesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRepositoryTransferredChangesOwner_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryTransferredChangesOwner fixture =
                RepositoryCatalogFixtures.webhookRepositoryTransferredChangesOwner();

        assertThat(GitHubWebhookRepositoryTransferredChangesOwnerBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRepositoryTransferredChangesOwnerFrom_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryTransferredChangesOwnerFrom fixture =
                RepositoryCatalogFixtures.webhookRepositoryTransferredChangesOwnerFrom();

        assertThat(GitHubWebhookRepositoryTransferredChangesOwnerFromBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRepositoryTransferredEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryTransferredEvent fixture =
                RepositoryCatalogFixtures.webhookRepositoryTransferredEvent();

        assertThat(GitHubWebhookRepositoryTransferredEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRepositoryUnarchivedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryUnarchivedEvent fixture =
                RepositoryCatalogFixtures.webhookRepositoryUnarchivedEvent();

        assertThat(GitHubWebhookRepositoryUnarchivedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
