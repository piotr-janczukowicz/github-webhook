package io.github.piotr_janczukowicz.github.webhook.pullrequestreviewcomment;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAuthorAssociation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestReviewCommentLinks;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestReviewCommentSide;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestReviewCommentSubjectType;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookReactions;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookPullRequestReviewCommentCreatedComment(
        @JsonProperty("_links") GitHubWebhookPullRequestReviewCommentLinks links,
        GitHubWebhookIssueAuthorAssociation authorAssociation,
        String body,
        String commitId,
        Instant createdAt,
        String diffHunk,
        String htmlUrl,
        long id,
        @Nullable Long inReplyToId,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Integer line,
        String nodeId,
        String originalCommitId,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Integer originalLine,
        int originalPosition,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Integer originalStartLine,
        String path,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Integer position,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Long pullRequestReviewId,
        String pullRequestUrl,
        GitHubWebhookReactions reactions,
        GitHubWebhookPullRequestReviewCommentSide side,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Integer startLine,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookPullRequestReviewCommentSide startSide,
        @Nullable GitHubWebhookPullRequestReviewCommentSubjectType subjectType,
        Instant updatedAt,
        String url,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookUser user) {
    public GitHubWebhookPullRequestReviewCommentCreatedComment {
        requireNonNull(links, "links");
        requireNonNull(authorAssociation, "authorAssociation");
        requireNonNull(body, "body");
        requireNonNull(commitId, "commitId");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(diffHunk, "diffHunk");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(originalCommitId, "originalCommitId");
        requireNonNull(path, "path");
        requireNonNull(pullRequestUrl, "pullRequestUrl");
        requireNonNull(reactions, "reactions");
        requireNonNull(side, "side");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(url, "url");
    }
}
