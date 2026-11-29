package io.github.piotr_janczukowicz.github.webhook.issues;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueActiveLockReason;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAuthorAssociation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueComment;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueDependenciesSummary;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueFieldValue;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssuePerformedViaGithubApp;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssuePullRequest;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueStatus;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueType;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookLabel;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMilestoneState;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookReactions;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSubIssuesSummary;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookIssuesOpenedChangesOldIssue(
        @Nullable GitHubWebhookIssueActiveLockReason activeLockReason,
        @Nullable GitHubWebhookUser assignee,
        @Nullable List<@Nullable GitHubWebhookUser> assignees,
        @Nullable GitHubWebhookIssueAuthorAssociation authorAssociation,
        @Nullable String body,
        @Nullable Instant closedAt,
        @Nullable Integer comments,
        @Nullable String commentsUrl,
        @Nullable Instant createdAt,
        @Nullable Boolean draft,
        @Nullable String eventsUrl,
        @Nullable String htmlUrl,
        long id,
        @Nullable List<GitHubWebhookLabel> labels,
        @Nullable String labelsUrl,
        @Nullable Boolean locked,
        @Nullable GitHubWebhookIssuesLockedIssueMilestone milestone,
        @Nullable String nodeId,
        int number,
        @Nullable GitHubWebhookIssuePerformedViaGithubApp performedViaGithubApp,
        @Nullable GitHubWebhookIssuePullRequest pullRequest,
        @Nullable GitHubWebhookReactions reactions,
        @Nullable String repositoryUrl,
        @Nullable GitHubWebhookSubIssuesSummary subIssuesSummary,
        @Nullable GitHubWebhookIssueDependenciesSummary issueDependenciesSummary,
        @Nullable List<GitHubWebhookIssueFieldValue> issueFieldValues,
        @Nullable GitHubWebhookIssueStatus status,
        @Nullable GitHubWebhookMilestoneState state,
        @Nullable String stateReason,
        @Nullable String timelineUrl,
        @Nullable String title,
        @Nullable Instant updatedAt,
        @Nullable String url,
        @Nullable GitHubWebhookIssueComment pinnedComment,
        @Nullable GitHubWebhookUser user,
        @Nullable GitHubWebhookIssueType type) {}
