package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookTagNamePatternBuilder {

    private GitHubWebhookTagNamePatternType type;
    private GitHubWebhookTagNamePatternParameters parameters;

    private GitHubWebhookTagNamePatternBuilder() {}

    public static GitHubWebhookTagNamePatternBuilder builder() {
        return new GitHubWebhookTagNamePatternBuilder();
    }

    public static GitHubWebhookTagNamePatternBuilder builder(final GitHubWebhookTagNamePattern from) {
        return new GitHubWebhookTagNamePatternBuilder()
                .type(from.type())
                .parameters(from.parameters());
    }

    public GitHubWebhookTagNamePatternBuilder type(final GitHubWebhookTagNamePatternType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookTagNamePatternBuilder parameters(final GitHubWebhookTagNamePatternParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubWebhookTagNamePattern build() {
        return new GitHubWebhookTagNamePattern(type, parameters);
    }
}
