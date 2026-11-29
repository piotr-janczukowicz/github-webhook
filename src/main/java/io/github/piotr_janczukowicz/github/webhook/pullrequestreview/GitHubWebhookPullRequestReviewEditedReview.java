package io.github.piotr_janczukowicz.github.webhook.pullrequestreview;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAuthorAssociation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookPullRequestReviewEditedReview(
        @JsonProperty("_links") GitHubWebhookPullRequestReviewEditedReviewLinks links,
        GitHubWebhookIssueAuthorAssociation authorAssociation,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String body,
        String commitId,
        String htmlUrl,
        long id,
        String nodeId,
        String pullRequestUrl,
        String state,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant submittedAt,
        @Nullable Instant updatedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookUser user) {
    public GitHubWebhookPullRequestReviewEditedReview {
        requireNonNull(links, "links");
        requireNonNull(authorAssociation, "authorAssociation");
        requireNonNull(commitId, "commitId");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(pullRequestUrl, "pullRequestUrl");
        requireNonNull(state, "state");
    }
}
