package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookWorkflowFileReferenceBuilder {

    private String path;
    private String ref;
    private long repositoryId;
    private String sha;

    private GitHubWebhookWorkflowFileReferenceBuilder() {}

    public static GitHubWebhookWorkflowFileReferenceBuilder builder() {
        return new GitHubWebhookWorkflowFileReferenceBuilder();
    }

    public static GitHubWebhookWorkflowFileReferenceBuilder builder(final GitHubWebhookWorkflowFileReference from) {
        return new GitHubWebhookWorkflowFileReferenceBuilder()
                .path(from.path())
                .ref(from.ref())
                .repositoryId(from.repositoryId())
                .sha(from.sha());
    }

    public GitHubWebhookWorkflowFileReferenceBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubWebhookWorkflowFileReferenceBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubWebhookWorkflowFileReferenceBuilder repositoryId(final long repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubWebhookWorkflowFileReferenceBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubWebhookWorkflowFileReference build() {
        return new GitHubWebhookWorkflowFileReference(path, ref, repositoryId, sha);
    }
}
