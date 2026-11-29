package io.github.piotr_janczukowicz.github.webhook.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueActiveLockReason;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAssignee;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAuthorAssociation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueComment;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueDependenciesSummary;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueFieldValue;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssuePullRequest;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueStatus;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueType;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssuesEditedIssueAssignee;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMilestone;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMilestoneState;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestLabeledLabel;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookReactions;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSubIssuesSummary;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUserWithoutViewType;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookIssuesReopenedIssue(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookIssueActiveLockReason activeLockReason,
        @Nullable GitHubWebhookUserWithoutViewType assignee,
        List<@Nullable GitHubWebhookIssuesEditedIssueAssignee> assignees,
        GitHubWebhookIssueAuthorAssociation authorAssociation,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String body,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant closedAt,
        int comments,
        String commentsUrl,
        Instant createdAt,
        @Nullable Boolean draft,
        String eventsUrl,
        String htmlUrl,
        long id,
        @Nullable List<@Nullable GitHubWebhookPullRequestLabeledLabel> labels,
        String labelsUrl,
        @Nullable Boolean locked,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookMilestone milestone,
        String nodeId,
        int number,
        @Nullable GitHubWebhookIssuesReopenedIssuePerformedViaGithubApp performedViaGithubApp,
        @Nullable GitHubWebhookIssuePullRequest pullRequest,
        GitHubWebhookReactions reactions,
        String repositoryUrl,
        @Nullable GitHubWebhookIssueComment pinnedComment,
        @Nullable GitHubWebhookSubIssuesSummary subIssuesSummary,
        @Nullable GitHubWebhookIssueDependenciesSummary issueDependenciesSummary,
        @Nullable List<GitHubWebhookIssueFieldValue> issueFieldValues,
        @Nullable GitHubWebhookIssueStatus status,
        GitHubWebhookMilestoneState state,
        @Nullable String stateReason,
        @Nullable String timelineUrl,
        String title,
        Instant updatedAt,
        String url,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookIssueAssignee user,
        @Nullable GitHubWebhookIssueType type) {
    public GitHubWebhookIssuesReopenedIssue {
        requireNonNull(assignees, "assignees");
        requireNonNull(authorAssociation, "authorAssociation");
        requireNonNull(commentsUrl, "commentsUrl");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(eventsUrl, "eventsUrl");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(labelsUrl, "labelsUrl");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(reactions, "reactions");
        requireNonNull(repositoryUrl, "repositoryUrl");
        requireNonNull(state, "state");
        requireNonNull(title, "title");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(url, "url");
    }
}
