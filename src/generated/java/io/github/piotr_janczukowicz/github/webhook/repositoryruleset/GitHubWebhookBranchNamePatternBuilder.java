package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookBranchNamePatternBuilder {

    private GitHubWebhookBranchNamePatternType type;
    private GitHubWebhookTagNamePatternParameters parameters;

    private GitHubWebhookBranchNamePatternBuilder() {}

    public static GitHubWebhookBranchNamePatternBuilder builder() {
        return new GitHubWebhookBranchNamePatternBuilder();
    }

    public static GitHubWebhookBranchNamePatternBuilder builder(final GitHubWebhookBranchNamePattern from) {
        return new GitHubWebhookBranchNamePatternBuilder()
                .type(from.type())
                .parameters(from.parameters());
    }

    public GitHubWebhookBranchNamePatternBuilder type(final GitHubWebhookBranchNamePatternType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookBranchNamePatternBuilder parameters(final GitHubWebhookTagNamePatternParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubWebhookBranchNamePattern build() {
        return new GitHubWebhookBranchNamePattern(type, parameters);
    }
}
