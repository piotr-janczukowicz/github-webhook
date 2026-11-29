package io.github.piotr_janczukowicz.github.webhook.pullrequestreview;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAssignee;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAuthorAssociation;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookPullRequestReviewDismissedReview(
        @JsonProperty("_links") GitHubWebhookPullRequestReviewEditedReviewLinks links,
        GitHubWebhookIssueAuthorAssociation authorAssociation,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String body,
        String commitId,
        String htmlUrl,
        long id,
        String nodeId,
        String pullRequestUrl,
        GitHubWebhookPullRequestReviewDismissedReviewState state,
        Instant submittedAt,
        @Nullable Instant updatedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookIssueAssignee user) {
    public GitHubWebhookPullRequestReviewDismissedReview {
        requireNonNull(links, "links");
        requireNonNull(authorAssociation, "authorAssociation");
        requireNonNull(commitId, "commitId");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(pullRequestUrl, "pullRequestUrl");
        requireNonNull(state, "state");
        requireNonNull(submittedAt, "submittedAt");
    }
}
