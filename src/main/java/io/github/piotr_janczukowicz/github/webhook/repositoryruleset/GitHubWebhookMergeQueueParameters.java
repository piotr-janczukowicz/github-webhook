package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookMergeQueueParameters(
        int checkResponseTimeoutMinutes,
        GitHubWebhookMergeQueueParametersGroupingStrategy groupingStrategy,
        int maxEntriesToBuild,
        int maxEntriesToMerge,
        GitHubWebhookMergeQueueParametersMergeMethod mergeMethod,
        int minEntriesToMerge,
        int minEntriesToMergeWaitMinutes) {
    public GitHubWebhookMergeQueueParameters {
        requireNonNull(groupingStrategy, "groupingStrategy");
        requireNonNull(mergeMethod, "mergeMethod");
    }
}
