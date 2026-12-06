package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubWebhookWorkflowsParametersBuilder {

    private Boolean doNotEnforceOnCreate;
    private List<GitHubWebhookWorkflowFileReference> workflows;

    private GitHubWebhookWorkflowsParametersBuilder() {}

    public static GitHubWebhookWorkflowsParametersBuilder builder() {
        return new GitHubWebhookWorkflowsParametersBuilder();
    }

    public static GitHubWebhookWorkflowsParametersBuilder builder(final GitHubWebhookWorkflowsParameters from) {
        return new GitHubWebhookWorkflowsParametersBuilder()
                .doNotEnforceOnCreate(from.doNotEnforceOnCreate())
                .workflows(from.workflows());
    }

    public GitHubWebhookWorkflowsParametersBuilder doNotEnforceOnCreate(final Boolean doNotEnforceOnCreate) {
        this.doNotEnforceOnCreate = doNotEnforceOnCreate;
        return this;
    }

    public GitHubWebhookWorkflowsParametersBuilder workflows(final List<GitHubWebhookWorkflowFileReference> workflows) {
        this.workflows = workflows;
        return this;
    }

    public GitHubWebhookWorkflowsParameters build() {
        return new GitHubWebhookWorkflowsParameters(doNotEnforceOnCreate, workflows);
    }
}
