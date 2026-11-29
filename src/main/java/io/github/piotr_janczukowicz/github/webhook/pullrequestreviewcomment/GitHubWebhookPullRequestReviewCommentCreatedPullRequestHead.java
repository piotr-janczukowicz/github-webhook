package io.github.piotr_janczukowicz.github.webhook.pullrequestreviewcomment;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookPullRequestReviewCommentCreatedPullRequestHead(
        String label,
        String ref,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookPullRequestReviewCommentCreatedPullRequestHeadRepo repo,

        String sha,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookUser user) {
    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestHead {
        requireNonNull(label, "label");
        requireNonNull(ref, "ref");
        requireNonNull(sha, "sha");
    }
}
