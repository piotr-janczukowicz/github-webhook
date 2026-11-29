package io.github.piotr_janczukowicz.github.webhook.issuecomment;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueActiveLockReason;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAssignee;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAuthorAssociation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueDependenciesSummary;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssuePerformedViaGithubApp;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssuePullRequest;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueReactions;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueType;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookLabel;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMilestone;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMilestoneState;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSubIssuesSummary;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookIssueCommentDeletedIssue(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookIssueActiveLockReason activeLockReason,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookIssueAssignee assignee,
        List<@Nullable GitHubWebhookIssueAssignee> assignees,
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
        List<GitHubWebhookLabel> labels,
        String labelsUrl,
        boolean locked,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookMilestone milestone,
        String nodeId,
        int number,
        @Nullable GitHubWebhookIssuePerformedViaGithubApp performedViaGithubApp,
        @Nullable GitHubWebhookIssuePullRequest pullRequest,
        GitHubWebhookIssueReactions reactions,
        String repositoryUrl,
        @Nullable GitHubWebhookSubIssuesSummary subIssuesSummary,
        @Nullable GitHubWebhookIssueDependenciesSummary issueDependenciesSummary,
        GitHubWebhookMilestoneState state,
        @Nullable String stateReason,
        @Nullable String timelineUrl,
        String title,
        @Nullable GitHubWebhookIssueType type,

        Instant updatedAt,

        String url,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookIssueAssignee user) {
    public GitHubWebhookIssueCommentDeletedIssue {
        requireNonNull(assignees, "assignees");
        requireNonNull(authorAssociation, "authorAssociation");
        requireNonNull(commentsUrl, "commentsUrl");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(eventsUrl, "eventsUrl");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(labels, "labels");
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
