package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookMergeQueueParametersBuilder {

    private int checkResponseTimeoutMinutes;
    private GitHubWebhookMergeQueueParametersGroupingStrategy groupingStrategy;
    private int maxEntriesToBuild;
    private int maxEntriesToMerge;
    private GitHubWebhookMergeQueueParametersMergeMethod mergeMethod;
    private int minEntriesToMerge;
    private int minEntriesToMergeWaitMinutes;

    private GitHubWebhookMergeQueueParametersBuilder() {}

    public static GitHubWebhookMergeQueueParametersBuilder builder() {
        return new GitHubWebhookMergeQueueParametersBuilder();
    }

    public static GitHubWebhookMergeQueueParametersBuilder builder(final GitHubWebhookMergeQueueParameters from) {
        return new GitHubWebhookMergeQueueParametersBuilder()
                .checkResponseTimeoutMinutes(from.checkResponseTimeoutMinutes())
                .groupingStrategy(from.groupingStrategy())
                .maxEntriesToBuild(from.maxEntriesToBuild())
                .maxEntriesToMerge(from.maxEntriesToMerge())
                .mergeMethod(from.mergeMethod())
                .minEntriesToMerge(from.minEntriesToMerge())
                .minEntriesToMergeWaitMinutes(from.minEntriesToMergeWaitMinutes());
    }

    public GitHubWebhookMergeQueueParametersBuilder checkResponseTimeoutMinutes(final int checkResponseTimeoutMinutes) {
        this.checkResponseTimeoutMinutes = checkResponseTimeoutMinutes;
        return this;
    }

    public GitHubWebhookMergeQueueParametersBuilder groupingStrategy(final GitHubWebhookMergeQueueParametersGroupingStrategy groupingStrategy) {
        this.groupingStrategy = groupingStrategy;
        return this;
    }

    public GitHubWebhookMergeQueueParametersBuilder maxEntriesToBuild(final int maxEntriesToBuild) {
        this.maxEntriesToBuild = maxEntriesToBuild;
        return this;
    }

    public GitHubWebhookMergeQueueParametersBuilder maxEntriesToMerge(final int maxEntriesToMerge) {
        this.maxEntriesToMerge = maxEntriesToMerge;
        return this;
    }

    public GitHubWebhookMergeQueueParametersBuilder mergeMethod(final GitHubWebhookMergeQueueParametersMergeMethod mergeMethod) {
        this.mergeMethod = mergeMethod;
        return this;
    }

    public GitHubWebhookMergeQueueParametersBuilder minEntriesToMerge(final int minEntriesToMerge) {
        this.minEntriesToMerge = minEntriesToMerge;
        return this;
    }

    public GitHubWebhookMergeQueueParametersBuilder minEntriesToMergeWaitMinutes(final int minEntriesToMergeWaitMinutes) {
        this.minEntriesToMergeWaitMinutes = minEntriesToMergeWaitMinutes;
        return this;
    }

    public GitHubWebhookMergeQueueParameters build() {
        return new GitHubWebhookMergeQueueParameters(checkResponseTimeoutMinutes, groupingStrategy, maxEntriesToBuild, maxEntriesToMerge, mergeMethod, minEntriesToMerge, minEntriesToMergeWaitMinutes);
    }
}
