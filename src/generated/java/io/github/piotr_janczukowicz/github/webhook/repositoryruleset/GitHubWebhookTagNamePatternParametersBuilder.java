package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookTagNamePatternParametersBuilder {

    private String name;
    private Boolean negate;
    private GitHubWebhookTagNamePatternParametersOperator operator;
    private String pattern;

    private GitHubWebhookTagNamePatternParametersBuilder() {}

    public static GitHubWebhookTagNamePatternParametersBuilder builder() {
        return new GitHubWebhookTagNamePatternParametersBuilder();
    }

    public static GitHubWebhookTagNamePatternParametersBuilder builder(final GitHubWebhookTagNamePatternParameters from) {
        return new GitHubWebhookTagNamePatternParametersBuilder()
                .name(from.name())
                .negate(from.negate())
                .operator(from.operator())
                .pattern(from.pattern());
    }

    public GitHubWebhookTagNamePatternParametersBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookTagNamePatternParametersBuilder negate(final Boolean negate) {
        this.negate = negate;
        return this;
    }

    public GitHubWebhookTagNamePatternParametersBuilder operator(final GitHubWebhookTagNamePatternParametersOperator operator) {
        this.operator = operator;
        return this;
    }

    public GitHubWebhookTagNamePatternParametersBuilder pattern(final String pattern) {
        this.pattern = pattern;
        return this;
    }

    public GitHubWebhookTagNamePatternParameters build() {
        return new GitHubWebhookTagNamePatternParameters(name, negate, operator, pattern);
    }
}
