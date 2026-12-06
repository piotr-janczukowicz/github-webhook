package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookCodeCoverageBuilder {

    private GitHubWebhookCodeCoverageType type;
    private GitHubWebhookCodeCoverageParameters parameters;

    private GitHubWebhookCodeCoverageBuilder() {}

    public static GitHubWebhookCodeCoverageBuilder builder() {
        return new GitHubWebhookCodeCoverageBuilder();
    }

    public static GitHubWebhookCodeCoverageBuilder builder(final GitHubWebhookCodeCoverage from) {
        return new GitHubWebhookCodeCoverageBuilder()
                .type(from.type())
                .parameters(from.parameters());
    }

    public GitHubWebhookCodeCoverageBuilder type(final GitHubWebhookCodeCoverageType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookCodeCoverageBuilder parameters(final GitHubWebhookCodeCoverageParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubWebhookCodeCoverage build() {
        return new GitHubWebhookCodeCoverage(type, parameters);
    }
}
