package io.github.piotr_janczukowicz.github.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookIssue(
        long id,
        String nodeId,
        String url,
        String repositoryUrl,
        String labelsUrl,
        String commentsUrl,
        String eventsUrl,
        String htmlUrl,
        int number,
        String state,
        @Nullable GitHubWebhookIssueStatus status,
        @Nullable GitHubWebhookIssueStateReason stateReason,
        String title,
        @Nullable String body,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookSimpleUser user,
        List<GitHubWebhookIssueLabel> labels,
        @Nullable List<GitHubWebhookSimpleUser> assignees,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookPullRequestMilestone milestone,
        boolean locked,
        @Nullable String activeLockReason,
        int comments,
        @Nullable GitHubWebhookIssuePullRequest pullRequest,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant closedAt,
        Instant createdAt,
        Instant updatedAt,
        @Nullable Boolean draft,
        @Nullable GitHubWebhookSimpleUser closedBy,
        @Nullable String bodyHtml,
        @Nullable String bodyText,
        @Nullable String timelineUrl,
        @Nullable GitHubWebhookIssueType type,
        @Nullable GitHubWebhookRepository repository,
        @Nullable GitHubWebhookGitHubApp performedViaGithubApp,
        @Nullable GitHubWebhookIssueAuthorAssociation authorAssociation,
        @Nullable GitHubWebhookReactions reactions,
        @Nullable GitHubWebhookSubIssuesSummary subIssuesSummary,
        @Nullable String parentIssueUrl,
        @Nullable GitHubWebhookIssueComment pinnedComment,
        @Nullable GitHubWebhookIssueDependenciesSummary issueDependenciesSummary,
        @Nullable List<GitHubWebhookIssueFieldValue> issueFieldValues) {
    public GitHubWebhookIssue {
        requireNonNull(nodeId, "nodeId");
        requireNonNull(url, "url");
        requireNonNull(repositoryUrl, "repositoryUrl");
        requireNonNull(labelsUrl, "labelsUrl");
        requireNonNull(commentsUrl, "commentsUrl");
        requireNonNull(eventsUrl, "eventsUrl");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(state, "state");
        requireNonNull(title, "title");
        requireNonNull(labels, "labels");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
    }
}
