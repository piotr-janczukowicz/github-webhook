package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookCreationBuilder {

    private GitHubWebhookCreationType type;

    private GitHubWebhookCreationBuilder() {}

    public static GitHubWebhookCreationBuilder builder() {
        return new GitHubWebhookCreationBuilder();
    }

    public static GitHubWebhookCreationBuilder builder(final GitHubWebhookCreation from) {
        return new GitHubWebhookCreationBuilder()
                .type(from.type());
    }

    public GitHubWebhookCreationBuilder type(final GitHubWebhookCreationType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookCreation build() {
        return new GitHubWebhookCreation(type);
    }
}
