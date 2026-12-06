package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookDeletionBuilder {

    private GitHubWebhookDeletionType type;

    private GitHubWebhookDeletionBuilder() {}

    public static GitHubWebhookDeletionBuilder builder() {
        return new GitHubWebhookDeletionBuilder();
    }

    public static GitHubWebhookDeletionBuilder builder(final GitHubWebhookDeletion from) {
        return new GitHubWebhookDeletionBuilder()
                .type(from.type());
    }

    public GitHubWebhookDeletionBuilder type(final GitHubWebhookDeletionType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookDeletion build() {
        return new GitHubWebhookDeletion(type);
    }
}
