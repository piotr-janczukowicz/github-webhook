package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookNugetMetadataValueDetailsBuilder {

    private String url;
    private String branch;
    private String commit;
    private String type;

    private GitHubWebhookNugetMetadataValueDetailsBuilder() {}

    public static GitHubWebhookNugetMetadataValueDetailsBuilder builder() {
        return new GitHubWebhookNugetMetadataValueDetailsBuilder();
    }

    public static GitHubWebhookNugetMetadataValueDetailsBuilder builder(final GitHubWebhookNugetMetadataValueDetails from) {
        return new GitHubWebhookNugetMetadataValueDetailsBuilder()
                .url(from.url())
                .branch(from.branch())
                .commit(from.commit())
                .type(from.type());
    }

    public GitHubWebhookNugetMetadataValueDetailsBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookNugetMetadataValueDetailsBuilder branch(final String branch) {
        this.branch = branch;
        return this;
    }

    public GitHubWebhookNugetMetadataValueDetailsBuilder commit(final String commit) {
        this.commit = commit;
        return this;
    }

    public GitHubWebhookNugetMetadataValueDetailsBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookNugetMetadataValueDetails build() {
        return new GitHubWebhookNugetMetadataValueDetails(url, branch, commit, type);
    }
}
