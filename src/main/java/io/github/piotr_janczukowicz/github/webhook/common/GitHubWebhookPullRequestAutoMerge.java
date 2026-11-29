package io.github.piotr_janczukowicz.github.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookPullRequestAutoMerge(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String commitMessage,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String commitTitle,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookUser enabledBy,
        GitHubWebhookPullRequestAutoMergeMergeMethod mergeMethod) {
    public GitHubWebhookPullRequestAutoMerge {
        requireNonNull(mergeMethod, "mergeMethod");
    }
}
