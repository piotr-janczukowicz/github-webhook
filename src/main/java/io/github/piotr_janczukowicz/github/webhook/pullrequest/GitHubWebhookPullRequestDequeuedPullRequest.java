package io.github.piotr_janczukowicz.github.webhook.pullrequest;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.Flavors;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookFlavor;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueActiveLockReason;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAssignee;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAuthorAssociation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookLabel;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMilestone;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMilestoneState;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestAutoMerge;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestDequeuedPullRequestRequestedReviewer;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestLinks;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestStack;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookTeam;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUserWithoutViewType;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubWebhookFlavor.CLOUD, GitHubWebhookFlavor.GHEC})
@RecordBuilder
public record GitHubWebhookPullRequestDequeuedPullRequest(
        @JsonProperty("_links") GitHubWebhookPullRequestLinks links,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookIssueActiveLockReason activeLockReason,
        @Nullable Integer additions,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookUser assignee,
        List<@Nullable GitHubWebhookUserWithoutViewType> assignees,
        GitHubWebhookIssueAuthorAssociation authorAssociation,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookPullRequestAutoMerge autoMerge,
        GitHubWebhookPullRequestDequeuedPullRequestBase base,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String body,
        @Nullable Integer changedFiles,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant closedAt,
        @Nullable Integer comments,
        String commentsUrl,
        @Nullable Integer commits,
        String commitsUrl,
        Instant createdAt,
        @Nullable Integer deletions,
        String diffUrl,
        boolean draft,
        GitHubWebhookPullRequestDequeuedPullRequestBase head,
        String htmlUrl,
        long id,
        String issueUrl,
        List<GitHubWebhookLabel> labels,
        boolean locked,
        @Nullable Boolean maintainerCanModify,
        @Nullable Boolean mergeable,
        @Nullable String mergeableState,
        @Nullable Boolean merged,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant mergedAt,
        @Nullable GitHubWebhookUser mergedBy,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookMilestone milestone,
        String nodeId,
        int number,
        String patchUrl,
        @Nullable Boolean rebaseable,
        List<GitHubWebhookPullRequestDequeuedPullRequestRequestedReviewer> requestedReviewers,
        List<GitHubWebhookTeam> requestedTeams,
        String reviewCommentUrl,
        @Nullable Integer reviewComments,
        String reviewCommentsUrl,
        @Nullable GitHubWebhookPullRequestStack stack,
        GitHubWebhookMilestoneState state,
        String statusesUrl,
        String title,
        Instant updatedAt,
        String url,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookIssueAssignee user) {
    public GitHubWebhookPullRequestDequeuedPullRequest {
        requireNonNull(links, "links");
        requireNonNull(assignees, "assignees");
        requireNonNull(authorAssociation, "authorAssociation");
        requireNonNull(base, "base");
        requireNonNull(commentsUrl, "commentsUrl");
        requireNonNull(commitsUrl, "commitsUrl");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(diffUrl, "diffUrl");
        requireNonNull(head, "head");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(issueUrl, "issueUrl");
        requireNonNull(labels, "labels");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(patchUrl, "patchUrl");
        requireNonNull(requestedReviewers, "requestedReviewers");
        requireNonNull(requestedTeams, "requestedTeams");
        requireNonNull(reviewCommentUrl, "reviewCommentUrl");
        requireNonNull(reviewCommentsUrl, "reviewCommentsUrl");
        requireNonNull(state, "state");
        requireNonNull(statusesUrl, "statusesUrl");
        requireNonNull(title, "title");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(url, "url");
    }
}
