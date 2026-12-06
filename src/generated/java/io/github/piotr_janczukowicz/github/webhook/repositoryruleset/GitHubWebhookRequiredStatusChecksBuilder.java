package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookRequiredStatusChecksBuilder {

    private GitHubWebhookRequiredStatusChecksType type;
    private GitHubWebhookRequiredStatusChecksParameters parameters;

    private GitHubWebhookRequiredStatusChecksBuilder() {}

    public static GitHubWebhookRequiredStatusChecksBuilder builder() {
        return new GitHubWebhookRequiredStatusChecksBuilder();
    }

    public static GitHubWebhookRequiredStatusChecksBuilder builder(final GitHubWebhookRequiredStatusChecks from) {
        return new GitHubWebhookRequiredStatusChecksBuilder()
                .type(from.type())
                .parameters(from.parameters());
    }

    public GitHubWebhookRequiredStatusChecksBuilder type(final GitHubWebhookRequiredStatusChecksType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookRequiredStatusChecksBuilder parameters(final GitHubWebhookRequiredStatusChecksParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubWebhookRequiredStatusChecks build() {
        return new GitHubWebhookRequiredStatusChecks(type, parameters);
    }
}
