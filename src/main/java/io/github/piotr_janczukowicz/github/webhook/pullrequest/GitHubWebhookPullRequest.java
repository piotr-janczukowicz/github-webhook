package io.github.piotr_janczukowicz.github.webhook.pullrequest;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookAutoMerge;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAuthorAssociation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMilestoneState;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestBase;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestLabel;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestLinks;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestMilestone;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestStack;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositoryMergeCommitMessage;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositoryMergeCommitTitle;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositorySquashMergeCommitMessage;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositorySquashMergeCommitTitle;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookTeamSimple;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookPullRequest(
        String url,
        long id,
        String nodeId,
        String htmlUrl,
        String diffUrl,
        String patchUrl,
        String issueUrl,
        String commitsUrl,
        String reviewCommentsUrl,
        String reviewCommentUrl,
        String commentsUrl,
        String statusesUrl,
        int number,
        GitHubWebhookMilestoneState state,
        boolean locked,
        String title,
        GitHubWebhookSimpleUser user,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String body,
        List<GitHubWebhookPullRequestLabel> labels,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookPullRequestMilestone milestone,
        @Nullable String activeLockReason,
        Instant createdAt,
        Instant updatedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant closedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant mergedAt,
        @Nullable List<GitHubWebhookSimpleUser> assignees,
        @Nullable List<GitHubWebhookSimpleUser> requestedReviewers,
        @Nullable List<GitHubWebhookTeamSimple> requestedTeams,
        GitHubWebhookPullRequestBase head,
        GitHubWebhookPullRequestBase base,
        @JsonProperty("_links") GitHubWebhookPullRequestLinks links,
        GitHubWebhookIssueAuthorAssociation authorAssociation,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookAutoMerge autoMerge,
        @Nullable GitHubWebhookPullRequestStack stack,
        @Nullable Boolean draft,
        boolean merged,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Boolean mergeable,
        @Nullable Boolean rebaseable,
        String mergeableState,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookSimpleUser mergedBy,
        int comments,
        int reviewComments,
        boolean maintainerCanModify,
        int commits,
        int additions,
        int deletions,
        int changedFiles,
        @Nullable Boolean allowAutoMerge,
        @Nullable Boolean allowUpdateBranch,
        @Nullable Boolean deleteBranchOnMerge,
        @Nullable GitHubWebhookRepositoryMergeCommitMessage mergeCommitMessage,
        @Nullable GitHubWebhookRepositoryMergeCommitTitle mergeCommitTitle,
        @Nullable GitHubWebhookRepositorySquashMergeCommitMessage squashMergeCommitMessage,
        @Nullable GitHubWebhookRepositorySquashMergeCommitTitle squashMergeCommitTitle,
        @Nullable Boolean useSquashPrTitleAsDefault) {
    public GitHubWebhookPullRequest {
        requireNonNull(url, "url");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(diffUrl, "diffUrl");
        requireNonNull(patchUrl, "patchUrl");
        requireNonNull(issueUrl, "issueUrl");
        requireNonNull(commitsUrl, "commitsUrl");
        requireNonNull(reviewCommentsUrl, "reviewCommentsUrl");
        requireNonNull(reviewCommentUrl, "reviewCommentUrl");
        requireNonNull(commentsUrl, "commentsUrl");
        requireNonNull(statusesUrl, "statusesUrl");
        requireNonNull(state, "state");
        requireNonNull(title, "title");
        requireNonNull(user, "user");
        requireNonNull(labels, "labels");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(head, "head");
        requireNonNull(base, "base");
        requireNonNull(links, "links");
        requireNonNull(authorAssociation, "authorAssociation");
        requireNonNull(mergeableState, "mergeableState");
    }
}
