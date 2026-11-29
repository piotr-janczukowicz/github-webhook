package io.github.piotr_janczukowicz.github.webhook.installationtarget;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import java.time.Instant;

final class InstallationTargetCatalogFixtures {

    private InstallationTargetCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookInstallationTargetRenamedAccount webhookInstallationTargetRenamedAccount() {
        return GitHubWebhookInstallationTargetRenamedAccountBuilder.builder()
                .archivedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .avatarUrl("avatar_url")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .eventsUrl("events_url")
                .followers(1)
                .followersUrl("followers_url")
                .following(1)
                .followingUrl("following_url")
                .gistsUrl("gists_url")
                .gravatarId("gravatar_id")
                .hasOrganizationProjects(true)
                .hasRepositoryProjects(true)
                .hooksUrl("hooks_url")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .isVerified(true)
                .issuesUrl("issues_url")
                .login("login")
                .membersUrl("members_url")
                .name("name")
                .nodeId("node_id")
                .organizationsUrl("organizations_url")
                .publicGists(1)
                .publicMembersUrl("public_members_url")
                .publicRepos(1)
                .receivedEventsUrl("received_events_url")
                .reposUrl("repos_url")
                .siteAdmin(true)
                .slug("slug")
                .starredUrl("starred_url")
                .subscriptionsUrl("subscriptions_url")
                .type("type")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .userViewType("user_view_type")
                .build();
    }

    static GitHubWebhookInstallationTargetRenamedChanges webhookInstallationTargetRenamedChanges() {
        return GitHubWebhookInstallationTargetRenamedChangesBuilder.builder()
                .login(CommonCatalogFixtures.webhookIssuesEditedChangesBody())
                .slug(CommonCatalogFixtures.webhookIssuesEditedChangesBody())
                .build();
    }

    static GitHubWebhookInstallationTargetRenamedEvent webhookInstallationTargetRenamedEvent() {
        return GitHubWebhookInstallationTargetRenamedEventBuilder.builder()
                .account(webhookInstallationTargetRenamedAccount())
                .changes(webhookInstallationTargetRenamedChanges())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .targetType("target_type")
                .build();
    }
}
