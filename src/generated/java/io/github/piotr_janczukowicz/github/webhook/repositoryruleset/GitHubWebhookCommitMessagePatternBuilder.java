package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookCommitMessagePatternBuilder {

    private GitHubWebhookCommitMessagePatternType type;
    private GitHubWebhookTagNamePatternParameters parameters;

    private GitHubWebhookCommitMessagePatternBuilder() {}

    public static GitHubWebhookCommitMessagePatternBuilder builder() {
        return new GitHubWebhookCommitMessagePatternBuilder();
    }

    public static GitHubWebhookCommitMessagePatternBuilder builder(final GitHubWebhookCommitMessagePattern from) {
        return new GitHubWebhookCommitMessagePatternBuilder()
                .type(from.type())
                .parameters(from.parameters());
    }

    public GitHubWebhookCommitMessagePatternBuilder type(final GitHubWebhookCommitMessagePatternType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookCommitMessagePatternBuilder parameters(final GitHubWebhookTagNamePatternParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubWebhookCommitMessagePattern build() {
        return new GitHubWebhookCommitMessagePattern(type, parameters);
    }
}
