package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookWorkflowsBuilder {

    private GitHubWebhookWorkflowsType type;
    private GitHubWebhookWorkflowsParameters parameters;

    private GitHubWebhookWorkflowsBuilder() {}

    public static GitHubWebhookWorkflowsBuilder builder() {
        return new GitHubWebhookWorkflowsBuilder();
    }

    public static GitHubWebhookWorkflowsBuilder builder(final GitHubWebhookWorkflows from) {
        return new GitHubWebhookWorkflowsBuilder()
                .type(from.type())
                .parameters(from.parameters());
    }

    public GitHubWebhookWorkflowsBuilder type(final GitHubWebhookWorkflowsType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookWorkflowsBuilder parameters(final GitHubWebhookWorkflowsParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubWebhookWorkflows build() {
        return new GitHubWebhookWorkflows(type, parameters);
    }
}
