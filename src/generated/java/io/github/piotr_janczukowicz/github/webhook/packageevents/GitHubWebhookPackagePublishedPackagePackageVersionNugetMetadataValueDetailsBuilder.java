package io.github.piotr_janczukowicz.github.webhook.packageevents;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValueDetailsBuilder {

    private String url;
    private String branch;
    private String commit;
    private String type;

    private GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValueDetailsBuilder() {}

    public static GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValueDetailsBuilder builder() {
        return new GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValueDetailsBuilder();
    }

    public static GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValueDetailsBuilder builder(final GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValueDetails from) {
        return new GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValueDetailsBuilder()
                .url(from.url())
                .branch(from.branch())
                .commit(from.commit())
                .type(from.type());
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValueDetailsBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValueDetailsBuilder branch(final String branch) {
        this.branch = branch;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValueDetailsBuilder commit(final String commit) {
        this.commit = commit;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValueDetailsBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValueDetails build() {
        return new GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValueDetails(url, branch, commit, type);
    }
}
