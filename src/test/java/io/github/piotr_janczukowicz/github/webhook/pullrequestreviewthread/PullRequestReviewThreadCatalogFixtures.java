package io.github.piotr_janczukowicz.github.webhook.pullrequestreviewthread;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueActiveLockReason;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAuthorAssociation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMilestoneState;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestAutoMergeMergeMethod;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestReviewCommentSide;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestReviewCommentSubjectType;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositoryPullRequestCreationPolicy;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositoryVisibility;
import java.time.Instant;
import java.util.List;

final class PullRequestReviewThreadCatalogFixtures {

    private PullRequestReviewThreadCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookMilestone webhookMilestone() {
        return GitHubWebhookMilestoneBuilder.builder()
                .closedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .closedIssues(1)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .creator(CommonCatalogFixtures.webhookUser())
                .description("description")
                .dueOn(Instant.parse("2026-01-01T00:00:00Z"))
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .labelsUrl("labels_url")
                .nodeId("node_id")
                .number(1)
                .openIssues(1)
                .state(GitHubWebhookMilestoneState.OPEN)
                .title("title")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .build();
    }

    static GitHubWebhookPullRequestReviewComment webhookPullRequestReviewComment() {
        return GitHubWebhookPullRequestReviewCommentBuilder.builder()
                .links(CommonCatalogFixtures.webhookPullRequestReviewCommentLinks())
                .authorAssociation(GitHubWebhookIssueAuthorAssociation.COLLABORATOR)
                .body("body")
                .commitId("commit_id")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .diffHunk("diff_hunk")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .inReplyToId(3_000_000_000L)
                .line(1)
                .nodeId("node_id")
                .originalCommitId("original_commit_id")
                .originalLine(1)
                .originalPosition(1)
                .originalStartLine(1)
                .path("path")
                .position(1)
                .pullRequestReviewId(3_000_000_000L)
                .pullRequestUrl("pull_request_url")
                .reactions(CommonCatalogFixtures.webhookReactions())
                .side(GitHubWebhookPullRequestReviewCommentSide.LEFT)
                .startLine(1)
                .startSide(GitHubWebhookPullRequestReviewCommentSide.LEFT)
                .subjectType(GitHubWebhookPullRequestReviewCommentSubjectType.LINE)
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .user(CommonCatalogFixtures.webhookIssueAssignee())
                .build();
    }

    static GitHubWebhookPullRequestReviewThreadResolvedEvent webhookPullRequestReviewThreadResolvedEvent() {
        return GitHubWebhookPullRequestReviewThreadResolvedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .pullRequest(webhookSimplePullRequest())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .thread(webhookPullRequestReviewThreadResolvedThread())
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    static GitHubWebhookPullRequestReviewThreadResolvedThread webhookPullRequestReviewThreadResolvedThread() {
        return GitHubWebhookPullRequestReviewThreadResolvedThreadBuilder.builder()
                .comments(List.of(webhookPullRequestReviewComment()))
                .nodeId("node_id")
                .build();
    }

    static GitHubWebhookPullRequestReviewThreadUnresolvedEvent webhookPullRequestReviewThreadUnresolvedEvent() {
        return GitHubWebhookPullRequestReviewThreadUnresolvedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .pullRequest(webhookPullRequestReviewThreadUnresolvedPullRequest())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .thread(webhookPullRequestReviewThreadUnresolvedThread())
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    static GitHubWebhookPullRequestReviewThreadUnresolvedPullRequest
            webhookPullRequestReviewThreadUnresolvedPullRequest() {
        return GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestBuilder.builder()
                .links(CommonCatalogFixtures.webhookPullRequestLinks())
                .activeLockReason(GitHubWebhookIssueActiveLockReason.RESOLVED)
                .assignee(CommonCatalogFixtures.webhookUser())
                .assignees(List.of(CommonCatalogFixtures.webhookUserWithoutViewType()))
                .authorAssociation(GitHubWebhookIssueAuthorAssociation.COLLABORATOR)
                .autoMerge(webhookPullRequestReviewThreadUnresolvedPullRequestAutoMerge())
                .base(webhookSimplePullRequestBase())
                .body("body")
                .closedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .commentsUrl("comments_url")
                .commitsUrl("commits_url")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .diffUrl("diff_url")
                .draft(true)
                .head(webhookSimplePullRequestBase())
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .issueUrl("issue_url")
                .labels(List.of(CommonCatalogFixtures.webhookLabel()))
                .locked(true)
                .mergedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .milestone(webhookMilestone())
                .nodeId("node_id")
                .number(1)
                .patchUrl("patch_url")
                .requestedReviewers(List.of(CommonCatalogFixtures.webhookTeam()))
                .requestedTeams(List.of(CommonCatalogFixtures.webhookTeam()))
                .reviewCommentUrl("review_comment_url")
                .reviewCommentsUrl("review_comments_url")
                .stack(CommonCatalogFixtures.webhookPullRequestStack())
                .state(GitHubWebhookMilestoneState.OPEN)
                .statusesUrl("statuses_url")
                .title("title")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .user(CommonCatalogFixtures.webhookUser())
                .build();
    }

    static GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestAutoMerge
            webhookPullRequestReviewThreadUnresolvedPullRequestAutoMerge() {
        return GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestAutoMergeBuilder.builder()
                .commitMessage("commit_message")
                .commitTitle("commit_title")
                .enabledBy(CommonCatalogFixtures.webhookUser())
                .mergeMethod(GitHubWebhookPullRequestAutoMergeMergeMethod.MERGE)
                .build();
    }

    static GitHubWebhookPullRequestReviewThreadUnresolvedThread webhookPullRequestReviewThreadUnresolvedThread() {
        return GitHubWebhookPullRequestReviewThreadUnresolvedThreadBuilder.builder()
                .comments(List.of(CommonCatalogFixtures.webhookReviewComment()))
                .nodeId("node_id")
                .build();
    }

    static GitHubWebhookRepository webhookRepository() {
        return GitHubWebhookRepositoryBuilder.builder()
                .allowAutoMerge(true)
                .allowForking(true)
                .allowMergeCommit(true)
                .allowRebaseMerge(true)
                .allowSquashMerge(true)
                .allowUpdateBranch(true)
                .archiveUrl("archive_url")
                .archived(true)
                .assigneesUrl("assignees_url")
                .blobsUrl("blobs_url")
                .branchesUrl("branches_url")
                .cloneUrl("clone_url")
                .collaboratorsUrl("collaborators_url")
                .commentsUrl("comments_url")
                .commitsUrl("commits_url")
                .compareUrl("compare_url")
                .contentsUrl("contents_url")
                .contributorsUrl("contributors_url")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .defaultBranch("default_branch")
                .deleteBranchOnMerge(true)
                .deploymentsUrl("deployments_url")
                .description("description")
                .disabled(true)
                .downloadsUrl("downloads_url")
                .eventsUrl("events_url")
                .fork(true)
                .forks(1)
                .forksCount(1)
                .forksUrl("forks_url")
                .fullName("full_name")
                .gitCommitsUrl("git_commits_url")
                .gitRefsUrl("git_refs_url")
                .gitTagsUrl("git_tags_url")
                .gitUrl("git_url")
                .hasDownloads(true)
                .hasIssues(true)
                .hasPages(true)
                .hasProjects(true)
                .hasWiki(true)
                .hasDiscussions(true)
                .hasPullRequests(true)
                .pullRequestCreationPolicy(GitHubWebhookRepositoryPullRequestCreationPolicy.ALL)
                .homepage("homepage")
                .hooksUrl("hooks_url")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .isTemplate(true)
                .issueCommentUrl("issue_comment_url")
                .issueEventsUrl("issue_events_url")
                .issuesUrl("issues_url")
                .keysUrl("keys_url")
                .labelsUrl("labels_url")
                .language("language")
                .languagesUrl("languages_url")
                .license(CommonCatalogFixtures.webhookLicense())
                .masterBranch("master_branch")
                .mergesUrl("merges_url")
                .milestonesUrl("milestones_url")
                .mirrorUrl("mirror_url")
                .name("name")
                .nodeId("node_id")
                .notificationsUrl("notifications_url")
                .openIssues(1)
                .openIssuesCount(1)
                .organization("organization")
                .owner(CommonCatalogFixtures.webhookUser())
                .permissions(CommonCatalogFixtures.webhookRepositoryPermissions())
                .privateValue(true)
                .publicValue(true)
                .pullsUrl("pulls_url")
                .pushedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .releasesUrl("releases_url")
                .roleName("role_name")
                .size(3_000_000_000L)
                .sshUrl("ssh_url")
                .stargazers(1)
                .stargazersCount(1)
                .stargazersUrl("stargazers_url")
                .statusesUrl("statuses_url")
                .subscribersUrl("subscribers_url")
                .subscriptionUrl("subscription_url")
                .svnUrl("svn_url")
                .tagsUrl("tags_url")
                .teamsUrl("teams_url")
                .topics(List.of("topic"))
                .treesUrl("trees_url")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .visibility(GitHubWebhookRepositoryVisibility.PUBLIC)
                .watchers(1)
                .watchersCount(1)
                .webCommitSignoffRequired(true)
                .build();
    }

    static GitHubWebhookSimplePullRequest webhookSimplePullRequest() {
        return GitHubWebhookSimplePullRequestBuilder.builder()
                .links(CommonCatalogFixtures.webhookPullRequestLinks())
                .activeLockReason(GitHubWebhookIssueActiveLockReason.RESOLVED)
                .assignee(CommonCatalogFixtures.webhookUser())
                .assignees(List.of(CommonCatalogFixtures.webhookUserWithoutViewType()))
                .authorAssociation(GitHubWebhookIssueAuthorAssociation.COLLABORATOR)
                .autoMerge(CommonCatalogFixtures.webhookPullRequestAutoMerge())
                .base(webhookSimplePullRequestBase())
                .body("body")
                .closedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .commentsUrl("comments_url")
                .commitsUrl("commits_url")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .diffUrl("diff_url")
                .draft(true)
                .head(webhookSimplePullRequestHead())
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .issueUrl("issue_url")
                .labels(List.of(CommonCatalogFixtures.webhookLabel()))
                .locked(true)
                .mergedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .milestone(webhookMilestone())
                .nodeId("node_id")
                .number(1)
                .patchUrl("patch_url")
                .requestedReviewers(List.of(CommonCatalogFixtures.webhookTeam()))
                .requestedTeams(List.of(CommonCatalogFixtures.webhookTeam()))
                .reviewCommentUrl("review_comment_url")
                .reviewCommentsUrl("review_comments_url")
                .stack(CommonCatalogFixtures.webhookPullRequestStack())
                .state(GitHubWebhookMilestoneState.OPEN)
                .statusesUrl("statuses_url")
                .title("title")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .user(CommonCatalogFixtures.webhookIssueAssignee())
                .build();
    }

    static GitHubWebhookSimplePullRequestBase webhookSimplePullRequestBase() {
        return GitHubWebhookSimplePullRequestBaseBuilder.builder()
                .label("label")
                .ref("ref")
                .repo(webhookRepository())
                .sha("sha")
                .user(CommonCatalogFixtures.webhookUser())
                .build();
    }

    static GitHubWebhookSimplePullRequestHead webhookSimplePullRequestHead() {
        return GitHubWebhookSimplePullRequestHeadBuilder.builder()
                .label("label")
                .ref("ref")
                .repo(webhookRepository())
                .sha("sha")
                .user(CommonCatalogFixtures.webhookUser())
                .build();
    }
}
