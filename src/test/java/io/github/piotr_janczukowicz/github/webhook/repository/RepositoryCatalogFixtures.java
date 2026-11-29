package io.github.piotr_janczukowicz.github.webhook.repository;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;

final class RepositoryCatalogFixtures {

    private RepositoryCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookOrganization webhookOrganization() {
        return GitHubWebhookOrganizationBuilder.builder()
                .avatarUrl("avatar_url")
                .description("description")
                .eventsUrl("events_url")
                .hooksUrl("hooks_url")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .issuesUrl("issues_url")
                .login("login")
                .membersUrl("members_url")
                .nodeId("node_id")
                .publicMembersUrl("public_members_url")
                .reposUrl("repos_url")
                .url("url")
                .build();
    }

    static GitHubWebhookRepositoryAnonymousAccessDisabledEvent webhookRepositoryAnonymousAccessDisabledEvent() {
        return GitHubWebhookRepositoryAnonymousAccessDisabledEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookRepositoryAnonymousAccessEnabledEvent webhookRepositoryAnonymousAccessEnabledEvent() {
        return GitHubWebhookRepositoryAnonymousAccessEnabledEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookRepositoryArchivedEvent webhookRepositoryArchivedEvent() {
        return GitHubWebhookRepositoryArchivedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookRepositoryCreatedEvent webhookRepositoryCreatedEvent() {
        return GitHubWebhookRepositoryCreatedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookRepositoryDeletedEvent webhookRepositoryDeletedEvent() {
        return GitHubWebhookRepositoryDeletedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookRepositoryEditedChanges webhookRepositoryEditedChanges() {
        return GitHubWebhookRepositoryEditedChangesBuilder.builder()
                .defaultBranch(CommonCatalogFixtures.webhookIssuesEditedChangesBody())
                .description(CommonCatalogFixtures.webhookProjectCardEditedChangesNote())
                .homepage(CommonCatalogFixtures.webhookProjectCardEditedChangesNote())
                .topics(CommonCatalogFixtures.webhookRepositoryEditedChangesTopics())
                .build();
    }

    static GitHubWebhookRepositoryEditedEvent webhookRepositoryEditedEvent() {
        return GitHubWebhookRepositoryEditedEventBuilder.builder()
                .changes(webhookRepositoryEditedChanges())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookRepositoryPrivatizedEvent webhookRepositoryPrivatizedEvent() {
        return GitHubWebhookRepositoryPrivatizedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookRepositoryPublicizedEvent webhookRepositoryPublicizedEvent() {
        return GitHubWebhookRepositoryPublicizedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookRepositoryRenamedChanges webhookRepositoryRenamedChanges() {
        return GitHubWebhookRepositoryRenamedChangesBuilder.builder()
                .repository(webhookRepositoryRenamedChangesRepository())
                .build();
    }

    static GitHubWebhookRepositoryRenamedChangesRepository webhookRepositoryRenamedChangesRepository() {
        return GitHubWebhookRepositoryRenamedChangesRepositoryBuilder.builder()
                .name(CommonCatalogFixtures.webhookIssuesEditedChangesBody())
                .build();
    }

    static GitHubWebhookRepositoryRenamedEvent webhookRepositoryRenamedEvent() {
        return GitHubWebhookRepositoryRenamedEventBuilder.builder()
                .changes(webhookRepositoryRenamedChanges())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookRepositoryTransferredChanges webhookRepositoryTransferredChanges() {
        return GitHubWebhookRepositoryTransferredChangesBuilder.builder()
                .owner(webhookRepositoryTransferredChangesOwner())
                .build();
    }

    static GitHubWebhookRepositoryTransferredChangesOwner webhookRepositoryTransferredChangesOwner() {
        return GitHubWebhookRepositoryTransferredChangesOwnerBuilder.builder()
                .from(webhookRepositoryTransferredChangesOwnerFrom())
                .build();
    }

    static GitHubWebhookRepositoryTransferredChangesOwnerFrom webhookRepositoryTransferredChangesOwnerFrom() {
        return GitHubWebhookRepositoryTransferredChangesOwnerFromBuilder.builder()
                .organization(webhookOrganization())
                .user(CommonCatalogFixtures.webhookUser())
                .build();
    }

    static GitHubWebhookRepositoryTransferredEvent webhookRepositoryTransferredEvent() {
        return GitHubWebhookRepositoryTransferredEventBuilder.builder()
                .changes(webhookRepositoryTransferredChanges())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookRepositoryUnarchivedEvent webhookRepositoryUnarchivedEvent() {
        return GitHubWebhookRepositoryUnarchivedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }
}
