package io.github.piotr_janczukowicz.github.webhook.member;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;

final class MemberCatalogFixtures {

    private MemberCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookMemberAddedChanges webhookMemberAddedChanges() {
        return GitHubWebhookMemberAddedChangesBuilder.builder()
                .permission(webhookMemberAddedChangesPermission())
                .roleName(webhookMemberAddedChangesRoleName())
                .build();
    }

    static GitHubWebhookMemberAddedChangesPermission webhookMemberAddedChangesPermission() {
        return GitHubWebhookMemberAddedChangesPermissionBuilder.builder()
                .to(GitHubWebhookMemberAddedChangesPermissionTo.WRITE)
                .build();
    }

    static GitHubWebhookMemberAddedChangesRoleName webhookMemberAddedChangesRoleName() {
        return GitHubWebhookMemberAddedChangesRoleNameBuilder.builder().to("to").build();
    }

    static GitHubWebhookMemberAddedEvent webhookMemberAddedEvent() {
        return GitHubWebhookMemberAddedEventBuilder.builder()
                .changes(webhookMemberAddedChanges())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .member(CommonCatalogFixtures.webhookUser())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookMemberEditedChanges webhookMemberEditedChanges() {
        return GitHubWebhookMemberEditedChangesBuilder.builder()
                .oldPermission(CommonCatalogFixtures.webhookIssuesEditedChangesBody())
                .permission(CommonCatalogFixtures.webhookMemberEditedChangesPermission())
                .build();
    }

    static GitHubWebhookMemberEditedEvent webhookMemberEditedEvent() {
        return GitHubWebhookMemberEditedEventBuilder.builder()
                .changes(webhookMemberEditedChanges())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .member(CommonCatalogFixtures.webhookUser())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookMemberRemovedEvent webhookMemberRemovedEvent() {
        return GitHubWebhookMemberRemovedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .member(CommonCatalogFixtures.webhookUser())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }
}
