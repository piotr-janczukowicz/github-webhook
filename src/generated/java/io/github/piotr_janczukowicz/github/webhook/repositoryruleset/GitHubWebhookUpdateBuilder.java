package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookUpdateBuilder {

    private GitHubWebhookUpdateType type;
    private GitHubWebhookUpdateParameters parameters;

    private GitHubWebhookUpdateBuilder() {}

    public static GitHubWebhookUpdateBuilder builder() {
        return new GitHubWebhookUpdateBuilder();
    }

    public static GitHubWebhookUpdateBuilder builder(final GitHubWebhookUpdate from) {
        return new GitHubWebhookUpdateBuilder()
                .type(from.type())
                .parameters(from.parameters());
    }

    public GitHubWebhookUpdateBuilder type(final GitHubWebhookUpdateType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookUpdateBuilder parameters(final GitHubWebhookUpdateParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubWebhookUpdate build() {
        return new GitHubWebhookUpdate(type, parameters);
    }
}
