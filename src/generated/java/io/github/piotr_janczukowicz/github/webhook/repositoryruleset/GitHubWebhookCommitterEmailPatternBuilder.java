package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookCommitterEmailPatternBuilder {

    private GitHubWebhookCommitterEmailPatternType type;
    private GitHubWebhookTagNamePatternParameters parameters;

    private GitHubWebhookCommitterEmailPatternBuilder() {}

    public static GitHubWebhookCommitterEmailPatternBuilder builder() {
        return new GitHubWebhookCommitterEmailPatternBuilder();
    }

    public static GitHubWebhookCommitterEmailPatternBuilder builder(final GitHubWebhookCommitterEmailPattern from) {
        return new GitHubWebhookCommitterEmailPatternBuilder()
                .type(from.type())
                .parameters(from.parameters());
    }

    public GitHubWebhookCommitterEmailPatternBuilder type(final GitHubWebhookCommitterEmailPatternType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookCommitterEmailPatternBuilder parameters(final GitHubWebhookTagNamePatternParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubWebhookCommitterEmailPattern build() {
        return new GitHubWebhookCommitterEmailPattern(type, parameters);
    }
}
