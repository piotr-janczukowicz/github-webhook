package io.github.piotr_janczukowicz.github.webhook.organization;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import java.time.Instant;
import java.util.List;

final class OrganizationCatalogFixtures {

    private OrganizationCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookMembership webhookMembership() {
        return GitHubWebhookMembershipBuilder.builder()
                .organizationUrl("organization_url")
                .role("role")
                .directMembership(true)
                .enterpriseTeamsProvidingIndirectMembership(List.of("enterprise_teams_providing_indirect_membership"))
                .state("state")
                .url("url")
                .user(CommonCatalogFixtures.webhookUser())
                .build();
    }

    static GitHubWebhookOrganizationDeletedEvent webhookOrganizationDeletedEvent() {
        return GitHubWebhookOrganizationDeletedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .membership(webhookMembership())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookOrganizationMemberAddedEvent webhookOrganizationMemberAddedEvent() {
        return GitHubWebhookOrganizationMemberAddedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .membership(webhookMembership())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookOrganizationMemberInvitedEvent webhookOrganizationMemberInvitedEvent() {
        return GitHubWebhookOrganizationMemberInvitedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .invitation(webhookOrganizationMemberInvitedInvitation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .user(CommonCatalogFixtures.webhookUser())
                .build();
    }

    static GitHubWebhookOrganizationMemberInvitedInvitation webhookOrganizationMemberInvitedInvitation() {
        return GitHubWebhookOrganizationMemberInvitedInvitationBuilder.builder()
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .email("email")
                .failedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .failedReason("failed_reason")
                .id(3_000_000_000L)
                .invitationTeamsUrl("invitation_teams_url")
                .inviter(CommonCatalogFixtures.webhookUser())
                .login("login")
                .nodeId("node_id")
                .role("role")
                .teamCount(1.5)
                .invitationSource("invitation_source")
                .build();
    }

    static GitHubWebhookOrganizationMemberRemovedEvent webhookOrganizationMemberRemovedEvent() {
        return GitHubWebhookOrganizationMemberRemovedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .membership(webhookMembership())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookOrganizationRenamedChanges webhookOrganizationRenamedChanges() {
        return GitHubWebhookOrganizationRenamedChangesBuilder.builder()
                .login(CommonCatalogFixtures.webhookProjectCardEditedChangesNote())
                .build();
    }

    static GitHubWebhookOrganizationRenamedEvent webhookOrganizationRenamedEvent() {
        return GitHubWebhookOrganizationRenamedEventBuilder.builder()
                .changes(webhookOrganizationRenamedChanges())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .membership(webhookMembership())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }
}
