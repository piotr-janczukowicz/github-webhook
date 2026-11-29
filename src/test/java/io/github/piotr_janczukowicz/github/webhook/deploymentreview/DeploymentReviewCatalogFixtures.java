package io.github.piotr_janczukowicz.github.webhook.deploymentreview;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDeploymentWorkflowRunConclusion;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDeploymentWorkflowRunStatus;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUserType;
import java.time.Instant;
import java.util.List;
import java.util.Map;

final class DeploymentReviewCatalogFixtures {

    private DeploymentReviewCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookDeploymentReviewApprovedEvent webhookDeploymentReviewApprovedEvent() {
        return GitHubWebhookDeploymentReviewApprovedEventBuilder.builder()
                .approver(CommonCatalogFixtures.webhookDeploymentReviewApprovedApprover())
                .comment("comment")
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .reviewers(List.of(webhookDeploymentReviewApprovedReviewer()))
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .since("since")
                .workflowJobRun(webhookDeploymentReviewApprovedWorkflowJobRun())
                .workflowJobRuns(List.of(webhookDeploymentReviewApprovedWorkflowJobRunsItem()))
                .workflowRun(webhookDeploymentWorkflowRun())
                .build();
    }

    static GitHubWebhookDeploymentReviewApprovedReviewer webhookDeploymentReviewApprovedReviewer() {
        return GitHubWebhookDeploymentReviewApprovedReviewerBuilder.builder()
                .reviewer(CommonCatalogFixtures.webhookUserWithoutViewType())
                .type(GitHubWebhookDeploymentReviewApprovedReviewerType.USER)
                .build();
    }

    static GitHubWebhookDeploymentReviewApprovedWorkflowJobRun webhookDeploymentReviewApprovedWorkflowJobRun() {
        return GitHubWebhookDeploymentReviewApprovedWorkflowJobRunBuilder.builder()
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .environment("environment")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .status("status")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    static GitHubWebhookDeploymentReviewApprovedWorkflowJobRunsItem
            webhookDeploymentReviewApprovedWorkflowJobRunsItem() {
        return GitHubWebhookDeploymentReviewApprovedWorkflowJobRunsItemBuilder.builder()
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .environment("environment")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .name("name")
                .status("status")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    static GitHubWebhookDeploymentReviewRejectedEvent webhookDeploymentReviewRejectedEvent() {
        return GitHubWebhookDeploymentReviewRejectedEventBuilder.builder()
                .approver(CommonCatalogFixtures.webhookDeploymentReviewApprovedApprover())
                .comment("comment")
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .reviewers(List.of(webhookDeploymentReviewApprovedReviewer()))
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .since("since")
                .workflowJobRun(webhookDeploymentReviewApprovedWorkflowJobRun())
                .workflowJobRuns(List.of(webhookDeploymentReviewRejectedWorkflowJobRun()))
                .workflowRun(webhookDeploymentReviewRejectedWorkflowRun())
                .build();
    }

    static GitHubWebhookDeploymentReviewRejectedWorkflowJobRun webhookDeploymentReviewRejectedWorkflowJobRun() {
        return GitHubWebhookDeploymentReviewRejectedWorkflowJobRunBuilder.builder()
                .conclusion("conclusion")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .environment("environment")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .name("name")
                .status("status")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    static GitHubWebhookDeploymentReviewRejectedWorkflowRun webhookDeploymentReviewRejectedWorkflowRun() {
        return GitHubWebhookDeploymentReviewRejectedWorkflowRunBuilder.builder()
                .actor(CommonCatalogFixtures.webhookUser())
                .artifactsUrl("artifacts_url")
                .cancelUrl("cancel_url")
                .checkSuiteId(3_000_000_000L)
                .checkSuiteNodeId("check_suite_node_id")
                .checkSuiteUrl("check_suite_url")
                .conclusion(GitHubWebhookDeploymentWorkflowRunConclusion.SUCCESS)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .event("event")
                .headBranch("head_branch")
                .headCommit(Map.of("key", "value"))
                .headRepository(webhookDeploymentWorkflowRunHeadRepository())
                .headSha("head_sha")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .jobsUrl("jobs_url")
                .logsUrl("logs_url")
                .name("name")
                .nodeId("node_id")
                .path("path")
                .previousAttemptUrl("previous_attempt_url")
                .pullRequests(List.of(CommonCatalogFixtures.webhookCheckRunPullRequest()))
                .referencedWorkflows(List.of(CommonCatalogFixtures.webhookDeploymentWorkflowRunReferencedWorkflow()))
                .repository(webhookDeploymentWorkflowRunHeadRepository())
                .rerunUrl("rerun_url")
                .runAttempt(1)
                .runNumber(1)
                .runStartedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .status(GitHubWebhookDeploymentReviewRejectedWorkflowRunStatus.REQUESTED)
                .triggeringActor(CommonCatalogFixtures.webhookUser())
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .workflowId(3_000_000_000L)
                .workflowUrl("workflow_url")
                .displayTitle("display_title")
                .build();
    }

    static GitHubWebhookDeploymentReviewRequestedEvent webhookDeploymentReviewRequestedEvent() {
        return GitHubWebhookDeploymentReviewRequestedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .environment("environment")
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .requestor(CommonCatalogFixtures.webhookUser())
                .reviewers(List.of(webhookDeploymentReviewRequestedReviewer()))
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .since("since")
                .workflowJobRun(webhookDeploymentReviewRequestedWorkflowJobRun())
                .workflowRun(webhookDeploymentWorkflowRun())
                .build();
    }

    static GitHubWebhookDeploymentReviewRequestedReviewer webhookDeploymentReviewRequestedReviewer() {
        return GitHubWebhookDeploymentReviewRequestedReviewerBuilder.builder()
                .reviewer(webhookDeploymentReviewRequestedReviewerValue())
                .type(GitHubWebhookDeploymentReviewRequestedReviewerType.USER)
                .build();
    }

    static GitHubWebhookDeploymentReviewRequestedReviewerValue webhookDeploymentReviewRequestedReviewerValue() {
        return GitHubWebhookDeploymentReviewRequestedReviewerValueBuilder.builder()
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
                .userViewType("user_view_type")
                .build();
    }

    static GitHubWebhookDeploymentReviewRequestedWorkflowJobRun webhookDeploymentReviewRequestedWorkflowJobRun() {
        return GitHubWebhookDeploymentReviewRequestedWorkflowJobRunBuilder.builder()
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .environment("environment")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .name("name")
                .status("status")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    static GitHubWebhookDeploymentWorkflowRun webhookDeploymentWorkflowRun() {
        return GitHubWebhookDeploymentWorkflowRunBuilder.builder()
                .actor(CommonCatalogFixtures.webhookUser())
                .artifactsUrl("artifacts_url")
                .cancelUrl("cancel_url")
                .checkSuiteId(3_000_000_000L)
                .checkSuiteNodeId("check_suite_node_id")
                .checkSuiteUrl("check_suite_url")
                .conclusion(GitHubWebhookDeploymentWorkflowRunConclusion.SUCCESS)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .displayTitle("display_title")
                .event("event")
                .headBranch("head_branch")
                .headCommit(Map.of("key", "value"))
                .headRepository(webhookDeploymentWorkflowRunHeadRepository())
                .headSha("head_sha")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .jobsUrl("jobs_url")
                .logsUrl("logs_url")
                .name("name")
                .nodeId("node_id")
                .path("path")
                .previousAttemptUrl("previous_attempt_url")
                .pullRequests(List.of(CommonCatalogFixtures.webhookCheckRunPullRequest()))
                .referencedWorkflows(List.of(CommonCatalogFixtures.webhookDeploymentWorkflowRunReferencedWorkflow()))
                .repository(webhookDeploymentWorkflowRunHeadRepository())
                .rerunUrl("rerun_url")
                .runAttempt(1)
                .runNumber(1)
                .runStartedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .status(GitHubWebhookDeploymentWorkflowRunStatus.REQUESTED)
                .triggeringActor(CommonCatalogFixtures.webhookUser())
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .workflowId(3_000_000_000L)
                .workflowUrl("workflow_url")
                .build();
    }

    static GitHubWebhookDeploymentWorkflowRunHeadRepository webhookDeploymentWorkflowRunHeadRepository() {
        return GitHubWebhookDeploymentWorkflowRunHeadRepositoryBuilder.builder()
                .archiveUrl("archive_url")
                .assigneesUrl("assignees_url")
                .blobsUrl("blobs_url")
                .branchesUrl("branches_url")
                .collaboratorsUrl("collaborators_url")
                .commentsUrl("comments_url")
                .commitsUrl("commits_url")
                .compareUrl("compare_url")
                .contentsUrl("contents_url")
                .contributorsUrl("contributors_url")
                .deploymentsUrl("deployments_url")
                .description("description")
                .downloadsUrl("downloads_url")
                .eventsUrl("events_url")
                .fork(true)
                .forksUrl("forks_url")
                .fullName("full_name")
                .gitCommitsUrl("git_commits_url")
                .gitRefsUrl("git_refs_url")
                .gitTagsUrl("git_tags_url")
                .hooksUrl("hooks_url")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .issueCommentUrl("issue_comment_url")
                .issueEventsUrl("issue_events_url")
                .issuesUrl("issues_url")
                .keysUrl("keys_url")
                .labelsUrl("labels_url")
                .languagesUrl("languages_url")
                .mergesUrl("merges_url")
                .milestonesUrl("milestones_url")
                .name("name")
                .nodeId("node_id")
                .notificationsUrl("notifications_url")
                .owner(CommonCatalogFixtures.webhookDeploymentReviewApprovedApprover())
                .privateValue(true)
                .pullsUrl("pulls_url")
                .releasesUrl("releases_url")
                .stargazersUrl("stargazers_url")
                .statusesUrl("statuses_url")
                .subscribersUrl("subscribers_url")
                .subscriptionUrl("subscription_url")
                .tagsUrl("tags_url")
                .teamsUrl("teams_url")
                .treesUrl("trees_url")
                .url("url")
                .build();
    }
}
