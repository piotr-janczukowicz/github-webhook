package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubWebhookRequiredDeploymentsParametersBuilder {

    private List<String> requiredDeploymentEnvironments;

    private GitHubWebhookRequiredDeploymentsParametersBuilder() {}

    public static GitHubWebhookRequiredDeploymentsParametersBuilder builder() {
        return new GitHubWebhookRequiredDeploymentsParametersBuilder();
    }

    public static GitHubWebhookRequiredDeploymentsParametersBuilder builder(final GitHubWebhookRequiredDeploymentsParameters from) {
        return new GitHubWebhookRequiredDeploymentsParametersBuilder()
                .requiredDeploymentEnvironments(from.requiredDeploymentEnvironments());
    }

    public GitHubWebhookRequiredDeploymentsParametersBuilder requiredDeploymentEnvironments(final List<String> requiredDeploymentEnvironments) {
        this.requiredDeploymentEnvironments = requiredDeploymentEnvironments;
        return this;
    }

    public GitHubWebhookRequiredDeploymentsParameters build() {
        return new GitHubWebhookRequiredDeploymentsParameters(requiredDeploymentEnvironments);
    }
}
