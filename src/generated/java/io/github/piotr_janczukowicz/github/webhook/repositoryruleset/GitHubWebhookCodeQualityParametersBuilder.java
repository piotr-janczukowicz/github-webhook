package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookCodeQualityParametersBuilder {

    private GitHubWebhookCodeQualityParametersSeverity severity;

    private GitHubWebhookCodeQualityParametersBuilder() {}

    public static GitHubWebhookCodeQualityParametersBuilder builder() {
        return new GitHubWebhookCodeQualityParametersBuilder();
    }

    public static GitHubWebhookCodeQualityParametersBuilder builder(final GitHubWebhookCodeQualityParameters from) {
        return new GitHubWebhookCodeQualityParametersBuilder()
                .severity(from.severity());
    }

    public GitHubWebhookCodeQualityParametersBuilder severity(final GitHubWebhookCodeQualityParametersSeverity severity) {
        this.severity = severity;
        return this;
    }

    public GitHubWebhookCodeQualityParameters build() {
        return new GitHubWebhookCodeQualityParameters(severity);
    }
}
