package io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPublicMonitoringAlertWebhookValidity;
import java.time.Instant;
import java.util.Map;

final class SecretScanningPublicMonitoringAlertCatalogFixtures {

    private SecretScanningPublicMonitoringAlertCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookBaseGist webhookBaseGist() {
        return GitHubWebhookBaseGistBuilder.builder()
                .url("url")
                .forksUrl("forks_url")
                .commitsUrl("commits_url")
                .id("id")
                .nodeId("node_id")
                .gitPullUrl("git_pull_url")
                .gitPushUrl("git_push_url")
                .htmlUrl("html_url")
                .files(Map.of("key", webhookBaseGistFiles()))
                .publicValue(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .description("description")
                .comments(1)
                .commentsEnabled(true)
                .commentsUrl("comments_url")
                .owner(CommonCatalogFixtures.webhookSimpleUser())
                .truncated(true)
                .build();
    }

    static GitHubWebhookBaseGistFiles webhookBaseGistFiles() {
        return GitHubWebhookBaseGistFilesBuilder.builder()
                .filename("filename")
                .type("type")
                .language("language")
                .rawUrl("raw_url")
                .size(3_000_000_000L)
                .encoding("encoding")
                .build();
    }

    static GitHubWebhookPublicMonitoringAlertWebhook webhookPublicMonitoringAlertWebhook() {
        return GitHubWebhookPublicMonitoringAlertWebhookBuilder.builder()
                .number(1)
                .url("url")
                .secretType("secret_type")
                .secretTypeDisplayName("secret_type_display_name")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .validity(GitHubWebhookPublicMonitoringAlertWebhookValidity.ACTIVE)
                .repository(webhookPublicMonitoringAlertWebhookRepository())
                .gist(webhookBaseGist())
                .attribution(webhookPublicMonitoringAlertWebhookAttribution())
                .build();
    }

    static GitHubWebhookPublicMonitoringAlertWebhookAttribution webhookPublicMonitoringAlertWebhookAttribution() {
        return GitHubWebhookPublicMonitoringAlertWebhookAttributionBuilder.builder()
                .secretAuthor(webhookPublicMonitoringAlertWebhookAttributionSecretAuthor())
                .committerEmail("committer_email")
                .commit(webhookPublicMonitoringAlertWebhookAttributionActionsLog())
                .wikiCommit(webhookPublicMonitoringAlertWebhookAttributionActionsLog())
                .issueTitle(webhookPublicMonitoringAlertWebhookAttributionActionsLog())
                .issueBody(webhookPublicMonitoringAlertWebhookAttributionActionsLog())
                .issueComment(webhookPublicMonitoringAlertWebhookAttributionActionsLog())
                .pullRequestTitle(webhookPublicMonitoringAlertWebhookAttributionActionsLog())
                .pullRequestBody(webhookPublicMonitoringAlertWebhookAttributionActionsLog())
                .pullRequestComment(webhookPublicMonitoringAlertWebhookAttributionActionsLog())
                .pullRequestReviewComment(webhookPublicMonitoringAlertWebhookAttributionActionsLog())
                .pullRequestReview(webhookPublicMonitoringAlertWebhookAttributionActionsLog())
                .pullRequestTimelineComment(webhookPublicMonitoringAlertWebhookAttributionActionsLog())
                .discussionTitle(webhookPublicMonitoringAlertWebhookAttributionActionsLog())
                .discussionBody(webhookPublicMonitoringAlertWebhookAttributionActionsLog())
                .discussionComment(webhookPublicMonitoringAlertWebhookAttributionActionsLog())
                .commitMetadata(webhookPublicMonitoringAlertWebhookAttributionActionsLog())
                .commitComment(webhookPublicMonitoringAlertWebhookAttributionActionsLog())
                .actionsLog(webhookPublicMonitoringAlertWebhookAttributionActionsLog())
                .gistBlob(webhookPublicMonitoringAlertWebhookAttributionActionsLog())
                .method(GitHubWebhookPublicMonitoringAlertWebhookAttributionMethod.MEMBER_ACTIVITY)
                .build();
    }

    static GitHubWebhookPublicMonitoringAlertWebhookAttributionActionsLog
            webhookPublicMonitoringAlertWebhookAttributionActionsLog() {
        return GitHubWebhookPublicMonitoringAlertWebhookAttributionActionsLogBuilder.builder()
                .path("path")
                .startLine(1)
                .endLine(1)
                .startColumn(1)
                .endColumn(1)
                .blobSha("blob_sha")
                .commitSha("commit_sha")
                .htmlUrl("html_url")
                .contentNumber(1)
                .contentId(3_000_000_000L)
                .build();
    }

    static GitHubWebhookPublicMonitoringAlertWebhookAttributionCommitBlobUrl
            webhookPublicMonitoringAlertWebhookAttributionCommitBlobUrl() {
        return GitHubWebhookPublicMonitoringAlertWebhookAttributionCommitBlobUrlBuilder.builder()
                .path("/example/secrets.txt")
                .startLine(1)
                .endLine(1)
                .startColumn(1)
                .endColumn(1)
                .blobSha("af5626b4a114abcb82d63db7c8082c3c4756e51b")
                .blobUrl("blob_url")
                .commitSha("af5626b4a114abcb82d63db7c8082c3c4756e51b")
                .commitUrl("commit_url")
                .htmlUrl("https://github.com/octocat/Hello-World/blob/af5626b/example/secrets.txt#L1-L1")
                .build();
    }

    static GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueBodyIssueBodyUrl
            webhookPublicMonitoringAlertWebhookAttributionIssueBodyIssueBodyUrl() {
        return GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueBodyIssueBodyUrlBuilder.builder()
                .issueBodyUrl("https://api.github.com/repos/octocat/Hello-World/issues/1347")
                .htmlUrl("https://github.com/octocat/Hello-World/issues/1")
                .build();
    }

    static GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueCommentIssueCommentUrl
            webhookPublicMonitoringAlertWebhookAttributionIssueCommentIssueCommentUrl() {
        return GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueCommentIssueCommentUrlBuilder.builder()
                .issueCommentUrl("https://api.github.com/repos/octocat/Hello-World/issues/comments/1081119451")
                .htmlUrl("https://github.com/octocat/Hello-World/issues/1#issuecomment-1081119451")
                .build();
    }

    static GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueTitleIssueTitleUrl
            webhookPublicMonitoringAlertWebhookAttributionIssueTitleIssueTitleUrl() {
        return GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueTitleIssueTitleUrlBuilder.builder()
                .issueTitleUrl("https://api.github.com/repos/octocat/Hello-World/issues/1347")
                .htmlUrl("https://github.com/octocat/Hello-World/issues/1")
                .build();
    }

    static GitHubWebhookPublicMonitoringAlertWebhookAttributionSecretAuthor
            webhookPublicMonitoringAlertWebhookAttributionSecretAuthor() {
        return GitHubWebhookPublicMonitoringAlertWebhookAttributionSecretAuthorBuilder.builder()
                .name("name")
                .email("email")
                .login("login")
                .id(3_000_000_000L)
                .nodeId("MDQ6VXNlcjE=")
                .avatarUrl("avatar_url")
                .gravatarId("41d064eb2195891e12d0413f63227ea7")
                .url("https://api.github.com/users/octocat")
                .htmlUrl("html_url")
                .followersUrl("https://api.github.com/users/octocat/followers")
                .followingUrl("https://api.github.com/users/octocat/following{/other_user}")
                .gistsUrl("https://api.github.com/users/octocat/gists{/gist_id}")
                .starredUrl("https://api.github.com/users/octocat/starred{/owner}{/repo}")
                .subscriptionsUrl("https://api.github.com/users/octocat/subscriptions")
                .organizationsUrl("https://api.github.com/users/octocat/orgs")
                .reposUrl("https://api.github.com/users/octocat/repos")
                .eventsUrl("https://api.github.com/users/octocat/events{/privacy}")
                .receivedEventsUrl("https://api.github.com/users/octocat/received_events")
                .type("User")
                .siteAdmin(true)
                .starredAt(Instant.parse("2026-01-01T00:00:00Z"))
                .userViewType("public")
                .build();
    }

    static GitHubWebhookPublicMonitoringAlertWebhookAttributionWikiCommitCommitUrl
            webhookPublicMonitoringAlertWebhookAttributionWikiCommitCommitUrl() {
        return GitHubWebhookPublicMonitoringAlertWebhookAttributionWikiCommitCommitUrlBuilder.builder()
                .path("/example/Home.md")
                .startLine(1)
                .endLine(1)
                .startColumn(1)
                .endColumn(1)
                .blobSha("af5626b4a114abcb82d63db7c8082c3c4756e51b")
                .pageUrl("https://github.com/octocat/Hello-World/wiki/Home/302c0b7e200761c9dd9b57e57db540ee0b4293a5")
                .commitSha("302c0b7e200761c9dd9b57e57db540ee0b4293a5")
                .commitUrl(
                        "https://github.com/octocat/Hello-World/wiki/_compare/302c0b7e200761c9dd9b57e57db540ee0b4293a5")
                .build();
    }

    static GitHubWebhookPublicMonitoringAlertWebhookRepository webhookPublicMonitoringAlertWebhookRepository() {
        return GitHubWebhookPublicMonitoringAlertWebhookRepositoryBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("MDEwOlJlcG9zaXRvcnkxMjk2MjY5")
                .name("name")
                .fullName("full_name")
                .owner(CommonCatalogFixtures.webhookSimpleUser())
                .privateValue(true)
                .htmlUrl("html_url")
                .description("This your first repo!")
                .fork(true)
                .url("https://api.github.com/repos/octocat/Hello-World")
                .archiveUrl("https://api.github.com/repos/octocat/Hello-World/{archive_format}{/ref}")
                .assigneesUrl("https://api.github.com/repos/octocat/Hello-World/assignees{/user}")
                .blobsUrl("https://api.github.com/repos/octocat/Hello-World/git/blobs{/sha}")
                .branchesUrl("https://api.github.com/repos/octocat/Hello-World/branches{/branch}")
                .collaboratorsUrl("https://api.github.com/repos/octocat/Hello-World/collaborators{/collaborator}")
                .commentsUrl("https://api.github.com/repos/octocat/Hello-World/comments{/number}")
                .commitsUrl("https://api.github.com/repos/octocat/Hello-World/commits{/sha}")
                .compareUrl("https://api.github.com/repos/octocat/Hello-World/compare/{base}...{head}")
                .contentsUrl("https://api.github.com/repos/octocat/Hello-World/contents/{+path}")
                .contributorsUrl("https://api.github.com/repos/octocat/Hello-World/contributors")
                .deploymentsUrl("https://api.github.com/repos/octocat/Hello-World/deployments")
                .downloadsUrl("https://api.github.com/repos/octocat/Hello-World/downloads")
                .eventsUrl("https://api.github.com/repos/octocat/Hello-World/events")
                .forksUrl("https://api.github.com/repos/octocat/Hello-World/forks")
                .gitCommitsUrl("https://api.github.com/repos/octocat/Hello-World/git/commits{/sha}")
                .gitRefsUrl("https://api.github.com/repos/octocat/Hello-World/git/refs{/sha}")
                .gitTagsUrl("https://api.github.com/repos/octocat/Hello-World/git/tags{/sha}")
                .issueCommentUrl("https://api.github.com/repos/octocat/Hello-World/issues/comments{/number}")
                .issueEventsUrl("https://api.github.com/repos/octocat/Hello-World/issues/events{/number}")
                .issuesUrl("https://api.github.com/repos/octocat/Hello-World/issues{/number}")
                .keysUrl("https://api.github.com/repos/octocat/Hello-World/keys{/key_id}")
                .labelsUrl("https://api.github.com/repos/octocat/Hello-World/labels{/name}")
                .languagesUrl("https://api.github.com/repos/octocat/Hello-World/languages")
                .mergesUrl("https://api.github.com/repos/octocat/Hello-World/merges")
                .milestonesUrl("https://api.github.com/repos/octocat/Hello-World/milestones{/number}")
                .notificationsUrl(
                        "https://api.github.com/repos/octocat/Hello-World/notifications{?since,all,participating}")
                .pullsUrl("https://api.github.com/repos/octocat/Hello-World/pulls{/number}")
                .releasesUrl("https://api.github.com/repos/octocat/Hello-World/releases{/id}")
                .stargazersUrl("https://api.github.com/repos/octocat/Hello-World/stargazers")
                .statusesUrl("https://api.github.com/repos/octocat/Hello-World/statuses/{sha}")
                .subscribersUrl("https://api.github.com/repos/octocat/Hello-World/subscribers")
                .subscriptionUrl("https://api.github.com/repos/octocat/Hello-World/subscription")
                .tagsUrl("https://api.github.com/repos/octocat/Hello-World/tags")
                .teamsUrl("https://api.github.com/repos/octocat/Hello-World/teams")
                .treesUrl("https://api.github.com/repos/octocat/Hello-World/git/trees{/sha}")
                .hooksUrl("https://api.github.com/repos/octocat/Hello-World/hooks")
                .build();
    }

    static GitHubWebhookSecretScanningPublicMonitoringAlertCreatedEvent
            webhookSecretScanningPublicMonitoringAlertCreatedEvent() {
        return GitHubWebhookSecretScanningPublicMonitoringAlertCreatedEventBuilder.builder()
                .alert(webhookPublicMonitoringAlertWebhook())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .build();
    }

    static GitHubWebhookSecretScanningPublicMonitoringAlertDismissedEvent
            webhookSecretScanningPublicMonitoringAlertDismissedEvent() {
        return GitHubWebhookSecretScanningPublicMonitoringAlertDismissedEventBuilder.builder()
                .alert(webhookPublicMonitoringAlertWebhook())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookSecretScanningPublicMonitoringAlertReopenedEvent
            webhookSecretScanningPublicMonitoringAlertReopenedEvent() {
        return GitHubWebhookSecretScanningPublicMonitoringAlertReopenedEventBuilder.builder()
                .alert(webhookPublicMonitoringAlertWebhook())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookSecretScanningPublicMonitoringAlertValidatedEvent
            webhookSecretScanningPublicMonitoringAlertValidatedEvent() {
        return GitHubWebhookSecretScanningPublicMonitoringAlertValidatedEventBuilder.builder()
                .alert(webhookPublicMonitoringAlertWebhook())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .build();
    }

    static GitHubWebhookWebhookAttributionDiscussionBodyDiscussionBodyUrl
            webhookWebhookAttributionDiscussionBodyDiscussionBodyUrl() {
        return GitHubWebhookWebhookAttributionDiscussionBodyDiscussionBodyUrlBuilder.builder()
                .discussionBodyUrl("https://github.com/community/community/discussions/39082#discussion-4566270")
                .build();
    }

    static GitHubWebhookWebhookAttributionDiscussionCommentDiscussionCommentUrl
            webhookWebhookAttributionDiscussionCommentDiscussionCommentUrl() {
        return GitHubWebhookWebhookAttributionDiscussionCommentDiscussionCommentUrlBuilder.builder()
                .discussionCommentUrl(
                        "https://github.com/community/community/discussions/39082#discussioncomment-4158232")
                .build();
    }

    static GitHubWebhookWebhookAttributionDiscussionTitleDiscussionTitleUrl
            webhookWebhookAttributionDiscussionTitleDiscussionTitleUrl() {
        return GitHubWebhookWebhookAttributionDiscussionTitleDiscussionTitleUrlBuilder.builder()
                .discussionTitleUrl("https://github.com/community/community/discussions/39082")
                .build();
    }

    static GitHubWebhookWebhookAttributionPullRequestBodyPullRequestBodyUrl
            webhookWebhookAttributionPullRequestBodyPullRequestBodyUrl() {
        return GitHubWebhookWebhookAttributionPullRequestBodyPullRequestBodyUrlBuilder.builder()
                .pullRequestBodyUrl("https://api.github.com/repos/octocat/Hello-World/pulls/2846")
                .htmlUrl("https://github.com/octocat/Hello-World/pull/2846")
                .build();
    }

    static GitHubWebhookWebhookAttributionPullRequestCommentPullRequestCommentUrl
            webhookWebhookAttributionPullRequestCommentPullRequestCommentUrl() {
        return GitHubWebhookWebhookAttributionPullRequestCommentPullRequestCommentUrlBuilder.builder()
                .pullRequestCommentUrl("https://api.github.com/repos/octocat/Hello-World/issues/comments/1081119451")
                .htmlUrl("https://github.com/octocat/Hello-World/pull/2846#issuecomment-1081119451")
                .build();
    }

    static GitHubWebhookWebhookAttributionPullRequestReviewCommentPullRequestReviewCommentUrl
            webhookWebhookAttributionPullRequestReviewCommentPullRequestReviewCommentUrl() {
        return GitHubWebhookWebhookAttributionPullRequestReviewCommentPullRequestReviewCommentUrlBuilder.builder()
                .pullRequestReviewCommentUrl("https://api.github.com/repos/octocat/Hello-World/pulls/comments/12")
                .htmlUrl("https://github.com/octocat/Hello-World/pull/2846#discussion_r12")
                .build();
    }

    static GitHubWebhookWebhookAttributionPullRequestReviewPullRequestReviewUrl
            webhookWebhookAttributionPullRequestReviewPullRequestReviewUrl() {
        return GitHubWebhookWebhookAttributionPullRequestReviewPullRequestReviewUrlBuilder.builder()
                .pullRequestReviewUrl("https://api.github.com/repos/octocat/Hello-World/pulls/2846/reviews/80")
                .htmlUrl("https://github.com/octocat/Hello-World/pull/2846#pullrequestreview-80")
                .build();
    }

    static GitHubWebhookWebhookAttributionPullRequestTitlePullRequestTitleUrl
            webhookWebhookAttributionPullRequestTitlePullRequestTitleUrl() {
        return GitHubWebhookWebhookAttributionPullRequestTitlePullRequestTitleUrlBuilder.builder()
                .pullRequestTitleUrl("https://api.github.com/repos/octocat/Hello-World/pulls/2846")
                .htmlUrl("https://github.com/octocat/Hello-World/pull/2846")
                .build();
    }
}
