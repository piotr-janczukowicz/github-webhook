package io.github.piotr_janczukowicz.github.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookAutoMerge(
        GitHubWebhookSimpleUser enabledBy,
        GitHubWebhookPullRequestAutoMergeMergeMethod mergeMethod,
        String commitTitle,
        String commitMessage) {
    public GitHubWebhookAutoMerge {
        requireNonNull(enabledBy, "enabledBy");
        requireNonNull(mergeMethod, "mergeMethod");
        requireNonNull(commitTitle, "commitTitle");
        requireNonNull(commitMessage, "commitMessage");
    }
}
