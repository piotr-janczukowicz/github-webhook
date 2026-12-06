package io.github.piotr_janczukowicz.github.webhook.repository;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class RepositoryCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookOrganizationIsCopied() {
        final GitHubWebhookOrganization fixture = RepositoryCatalogFixtures.webhookOrganization();

        assertThat(GitHubWebhookOrganizationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryAnonymousAccessDisabledEventIsCopied() {
        final GitHubWebhookRepositoryAnonymousAccessDisabledEvent fixture =
                RepositoryCatalogFixtures.webhookRepositoryAnonymousAccessDisabledEvent();

        assertThat(GitHubWebhookRepositoryAnonymousAccessDisabledEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryAnonymousAccessEnabledEventIsCopied() {
        final GitHubWebhookRepositoryAnonymousAccessEnabledEvent fixture =
                RepositoryCatalogFixtures.webhookRepositoryAnonymousAccessEnabledEvent();

        assertThat(GitHubWebhookRepositoryAnonymousAccessEnabledEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryArchivedEventIsCopied() {
        final GitHubWebhookRepositoryArchivedEvent fixture = RepositoryCatalogFixtures.webhookRepositoryArchivedEvent();

        assertThat(GitHubWebhookRepositoryArchivedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryCreatedEventIsCopied() {
        final GitHubWebhookRepositoryCreatedEvent fixture = RepositoryCatalogFixtures.webhookRepositoryCreatedEvent();

        assertThat(GitHubWebhookRepositoryCreatedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryDeletedEventIsCopied() {
        final GitHubWebhookRepositoryDeletedEvent fixture = RepositoryCatalogFixtures.webhookRepositoryDeletedEvent();

        assertThat(GitHubWebhookRepositoryDeletedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryEditedChangesIsCopied() {
        final GitHubWebhookRepositoryEditedChanges fixture = RepositoryCatalogFixtures.webhookRepositoryEditedChanges();

        assertThat(GitHubWebhookRepositoryEditedChangesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryEditedEventIsCopied() {
        final GitHubWebhookRepositoryEditedEvent fixture = RepositoryCatalogFixtures.webhookRepositoryEditedEvent();

        assertThat(GitHubWebhookRepositoryEditedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryPrivatizedEventIsCopied() {
        final GitHubWebhookRepositoryPrivatizedEvent fixture =
                RepositoryCatalogFixtures.webhookRepositoryPrivatizedEvent();

        assertThat(GitHubWebhookRepositoryPrivatizedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryPublicizedEventIsCopied() {
        final GitHubWebhookRepositoryPublicizedEvent fixture =
                RepositoryCatalogFixtures.webhookRepositoryPublicizedEvent();

        assertThat(GitHubWebhookRepositoryPublicizedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryRenamedChangesIsCopied() {
        final GitHubWebhookRepositoryRenamedChanges fixture =
                RepositoryCatalogFixtures.webhookRepositoryRenamedChanges();

        assertThat(GitHubWebhookRepositoryRenamedChangesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryRenamedChangesRepositoryIsCopied() {
        final GitHubWebhookRepositoryRenamedChangesRepository fixture =
                RepositoryCatalogFixtures.webhookRepositoryRenamedChangesRepository();

        assertThat(GitHubWebhookRepositoryRenamedChangesRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryRenamedEventIsCopied() {
        final GitHubWebhookRepositoryRenamedEvent fixture = RepositoryCatalogFixtures.webhookRepositoryRenamedEvent();

        assertThat(GitHubWebhookRepositoryRenamedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryTransferredChangesIsCopied() {
        final GitHubWebhookRepositoryTransferredChanges fixture =
                RepositoryCatalogFixtures.webhookRepositoryTransferredChanges();

        assertThat(GitHubWebhookRepositoryTransferredChangesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryTransferredChangesOwnerIsCopied() {
        final GitHubWebhookRepositoryTransferredChangesOwner fixture =
                RepositoryCatalogFixtures.webhookRepositoryTransferredChangesOwner();

        assertThat(GitHubWebhookRepositoryTransferredChangesOwnerBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryTransferredChangesOwnerFromIsCopied() {
        final GitHubWebhookRepositoryTransferredChangesOwnerFrom fixture =
                RepositoryCatalogFixtures.webhookRepositoryTransferredChangesOwnerFrom();

        assertThat(GitHubWebhookRepositoryTransferredChangesOwnerFromBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryTransferredEventIsCopied() {
        final GitHubWebhookRepositoryTransferredEvent fixture =
                RepositoryCatalogFixtures.webhookRepositoryTransferredEvent();

        assertThat(GitHubWebhookRepositoryTransferredEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryUnarchivedEventIsCopied() {
        final GitHubWebhookRepositoryUnarchivedEvent fixture =
                RepositoryCatalogFixtures.webhookRepositoryUnarchivedEvent();

        assertThat(GitHubWebhookRepositoryUnarchivedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
