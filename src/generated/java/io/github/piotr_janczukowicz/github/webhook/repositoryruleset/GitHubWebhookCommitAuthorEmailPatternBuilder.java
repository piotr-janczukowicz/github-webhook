package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookCommitAuthorEmailPatternBuilder {

    private GitHubWebhookCommitAuthorEmailPatternType type;
    private GitHubWebhookTagNamePatternParameters parameters;

    private GitHubWebhookCommitAuthorEmailPatternBuilder() {}

    public static GitHubWebhookCommitAuthorEmailPatternBuilder builder() {
        return new GitHubWebhookCommitAuthorEmailPatternBuilder();
    }

    public static GitHubWebhookCommitAuthorEmailPatternBuilder builder(final GitHubWebhookCommitAuthorEmailPattern from) {
        return new GitHubWebhookCommitAuthorEmailPatternBuilder()
                .type(from.type())
                .parameters(from.parameters());
    }

    public GitHubWebhookCommitAuthorEmailPatternBuilder type(final GitHubWebhookCommitAuthorEmailPatternType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookCommitAuthorEmailPatternBuilder parameters(final GitHubWebhookTagNamePatternParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubWebhookCommitAuthorEmailPattern build() {
        return new GitHubWebhookCommitAuthorEmailPattern(type, parameters);
    }
}
