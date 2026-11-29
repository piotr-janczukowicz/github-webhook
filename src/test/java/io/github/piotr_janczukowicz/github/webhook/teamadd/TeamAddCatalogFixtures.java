package io.github.piotr_janczukowicz.github.webhook.teamadd;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookTeamNotificationSetting;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookTeamPrivacy;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookTeamType;

final class TeamAddCatalogFixtures {

    private TeamAddCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookTeam webhookTeam() {
        return GitHubWebhookTeamBuilder.builder()
                .deleted(true)
                .description("description")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .membersUrl("members_url")
                .name("name")
                .nodeId("node_id")
                .parent(webhookTeamParent())
                .permission("permission")
                .privacy(GitHubWebhookTeamPrivacy.OPEN)
                .notificationSetting(GitHubWebhookTeamNotificationSetting.NOTIFICATIONS_ENABLED)
                .repositoriesUrl("repositories_url")
                .slug("slug")
                .url("url")
                .type(GitHubWebhookTeamType.ENTERPRISE)
                .organizationId(3_000_000_000L)
                .enterpriseId(3_000_000_000L)
                .build();
    }

    static GitHubWebhookTeamAddEvent webhookTeamAddEvent() {
        return GitHubWebhookTeamAddEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .team(webhookTeam())
                .build();
    }

    static GitHubWebhookTeamParent webhookTeamParent() {
        return GitHubWebhookTeamParentBuilder.builder()
                .description("description")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .membersUrl("members_url")
                .name("name")
                .nodeId("node_id")
                .permission("permission")
                .privacy(GitHubWebhookTeamPrivacy.OPEN)
                .notificationSetting(GitHubWebhookTeamNotificationSetting.NOTIFICATIONS_ENABLED)
                .repositoriesUrl("repositories_url")
                .slug("slug")
                .url("url")
                .type(GitHubWebhookTeamType.ENTERPRISE)
                .organizationId(3_000_000_000L)
                .enterpriseId(3_000_000_000L)
                .build();
    }
}
