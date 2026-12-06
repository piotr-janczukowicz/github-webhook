package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookRequiredDeploymentsBuilder {

    private GitHubWebhookRequiredDeploymentsType type;
    private GitHubWebhookRequiredDeploymentsParameters parameters;

    private GitHubWebhookRequiredDeploymentsBuilder() {}

    public static GitHubWebhookRequiredDeploymentsBuilder builder() {
        return new GitHubWebhookRequiredDeploymentsBuilder();
    }

    public static GitHubWebhookRequiredDeploymentsBuilder builder(final GitHubWebhookRequiredDeployments from) {
        return new GitHubWebhookRequiredDeploymentsBuilder()
                .type(from.type())
                .parameters(from.parameters());
    }

    public GitHubWebhookRequiredDeploymentsBuilder type(final GitHubWebhookRequiredDeploymentsType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookRequiredDeploymentsBuilder parameters(final GitHubWebhookRequiredDeploymentsParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubWebhookRequiredDeployments build() {
        return new GitHubWebhookRequiredDeployments(type, parameters);
    }
}
