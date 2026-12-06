package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookDeploymentWorkflowRunReferencedWorkflowBuilder {

    private String path;
    private String ref;
    private String sha;

    private GitHubWebhookDeploymentWorkflowRunReferencedWorkflowBuilder() {}

    public static GitHubWebhookDeploymentWorkflowRunReferencedWorkflowBuilder builder() {
        return new GitHubWebhookDeploymentWorkflowRunReferencedWorkflowBuilder();
    }

    public static GitHubWebhookDeploymentWorkflowRunReferencedWorkflowBuilder builder(final GitHubWebhookDeploymentWorkflowRunReferencedWorkflow from) {
        return new GitHubWebhookDeploymentWorkflowRunReferencedWorkflowBuilder()
                .path(from.path())
                .ref(from.ref())
                .sha(from.sha());
    }

    public GitHubWebhookDeploymentWorkflowRunReferencedWorkflowBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubWebhookDeploymentWorkflowRunReferencedWorkflowBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubWebhookDeploymentWorkflowRunReferencedWorkflowBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubWebhookDeploymentWorkflowRunReferencedWorkflow build() {
        return new GitHubWebhookDeploymentWorkflowRunReferencedWorkflow(path, ref, sha);
    }
}
