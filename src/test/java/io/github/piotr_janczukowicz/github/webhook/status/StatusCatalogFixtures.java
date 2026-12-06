package io.github.piotr_janczukowicz.github.webhook.status;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUserType;
import java.time.Instant;
import java.util.List;

final class StatusCatalogFixtures {

    private StatusCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookCommitter webhookCommitter() {
        return GitHubWebhookCommitterBuilder.builder()
                .date(Instant.parse("2026-01-01T00:00:00Z"))
                .email("email")
                .name("name")
                .username("username")
                .build();
    }

    static GitHubWebhookStatusBranch webhookStatusBranch() {
        return GitHubWebhookStatusBranchBuilder.builder()
                .commit(webhookStatusBranchCommit())
                .name("name")
                .isProtected(true)
                .build();
    }

    static GitHubWebhookStatusBranchCommit webhookStatusBranchCommit() {
        return GitHubWebhookStatusBranchCommitBuilder.builder()
                .sha("sha")
                .url("url")
                .build();
    }

    static GitHubWebhookStatusCommit webhookStatusCommit() {
        return GitHubWebhookStatusCommitBuilder.builder()
                .author(webhookUser())
                .commentsUrl("comments_url")
                .commit(webhookStatusCommitValue())
                .committer(webhookUser())
                .htmlUrl("html_url")
                .nodeId("node_id")
                .parents(List.of(webhookStatusCommitParent()))
                .sha("sha")
                .url("url")
                .build();
    }

    static GitHubWebhookStatusCommitParent webhookStatusCommitParent() {
        return GitHubWebhookStatusCommitParentBuilder.builder()
                .htmlUrl("html_url")
                .sha("sha")
                .url("url")
                .build();
    }

    static GitHubWebhookStatusCommitValue webhookStatusCommitValue() {
        return GitHubWebhookStatusCommitValueBuilder.builder()
                .author(webhookCommitter())
                .commentCount(1)
                .committer(webhookCommitter())
                .message("message")
                .tree(webhookStatusCommitValueTree())
                .url("url")
                .verification(webhookStatusCommitValueVerification())
                .build();
    }

    static GitHubWebhookStatusCommitValueTree webhookStatusCommitValueTree() {
        return GitHubWebhookStatusCommitValueTreeBuilder.builder()
                .sha("sha")
                .url("url")
                .build();
    }

    static GitHubWebhookStatusCommitValueVerification webhookStatusCommitValueVerification() {
        return GitHubWebhookStatusCommitValueVerificationBuilder.builder()
                .payload("payload")
                .reason(GitHubWebhookStatusCommitValueVerificationReason.EXPIRED_KEY)
                .signature("signature")
                .verified(true)
                .verifiedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    static GitHubWebhookStatusEvent webhookStatusEvent() {
        return GitHubWebhookStatusEventBuilder.builder()
                .avatarUrl("avatar_url")
                .branches(List.of(webhookStatusBranch()))
                .commit(webhookStatusCommit())
                .context("context")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .description("description")
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .id(3_000_000_000L)
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .name("name")
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .sha("sha")
                .state(GitHubWebhookStatusState.PENDING)
                .targetUrl("target_url")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    static GitHubWebhookUser webhookUser() {
        return GitHubWebhookUserBuilder.builder()
                .avatarUrl("avatar_url")
                .deleted(true)
                .email("email")
                .eventsUrl("events_url")
                .followersUrl("followers_url")
                .followingUrl("following_url")
                .gistsUrl("gists_url")
                .gravatarId("gravatar_id")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .login("login")
                .name("name")
                .nodeId("node_id")
                .organizationsUrl("organizations_url")
                .receivedEventsUrl("received_events_url")
                .reposUrl("repos_url")
                .siteAdmin(true)
                .starredUrl("starred_url")
                .subscriptionsUrl("subscriptions_url")
                .type(GitHubWebhookUserType.BOT)
                .url("url")
                .build();
    }
}
