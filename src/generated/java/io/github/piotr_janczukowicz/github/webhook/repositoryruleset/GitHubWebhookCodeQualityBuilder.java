package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookCodeQualityBuilder {

    private GitHubWebhookCodeQualityType type;
    private GitHubWebhookCodeQualityParameters parameters;

    private GitHubWebhookCodeQualityBuilder() {}

    public static GitHubWebhookCodeQualityBuilder builder() {
        return new GitHubWebhookCodeQualityBuilder();
    }

    public static GitHubWebhookCodeQualityBuilder builder(final GitHubWebhookCodeQuality from) {
        return new GitHubWebhookCodeQualityBuilder()
                .type(from.type())
                .parameters(from.parameters());
    }

    public GitHubWebhookCodeQualityBuilder type(final GitHubWebhookCodeQualityType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookCodeQualityBuilder parameters(final GitHubWebhookCodeQualityParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubWebhookCodeQuality build() {
        return new GitHubWebhookCodeQuality(type, parameters);
    }
}
