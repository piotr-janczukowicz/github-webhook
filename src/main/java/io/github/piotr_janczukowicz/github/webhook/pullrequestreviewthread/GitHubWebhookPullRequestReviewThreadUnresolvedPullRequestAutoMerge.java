package io.github.piotr_janczukowicz.github.webhook.pullrequestreviewthread;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestAutoMergeMergeMethod;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestAutoMerge(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String commitMessage,
        String commitTitle,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookUser enabledBy,
        GitHubWebhookPullRequestAutoMergeMergeMethod mergeMethod) {
    public GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestAutoMerge {
        requireNonNull(commitTitle, "commitTitle");
        requireNonNull(mergeMethod, "mergeMethod");
    }
}
