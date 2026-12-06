package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookMergeQueueBuilder {

    private GitHubWebhookMergeQueueType type;
    private GitHubWebhookMergeQueueParameters parameters;

    private GitHubWebhookMergeQueueBuilder() {}

    public static GitHubWebhookMergeQueueBuilder builder() {
        return new GitHubWebhookMergeQueueBuilder();
    }

    public static GitHubWebhookMergeQueueBuilder builder(final GitHubWebhookMergeQueue from) {
        return new GitHubWebhookMergeQueueBuilder()
                .type(from.type())
                .parameters(from.parameters());
    }

    public GitHubWebhookMergeQueueBuilder type(final GitHubWebhookMergeQueueType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookMergeQueueBuilder parameters(final GitHubWebhookMergeQueueParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubWebhookMergeQueue build() {
        return new GitHubWebhookMergeQueue(type, parameters);
    }
}
