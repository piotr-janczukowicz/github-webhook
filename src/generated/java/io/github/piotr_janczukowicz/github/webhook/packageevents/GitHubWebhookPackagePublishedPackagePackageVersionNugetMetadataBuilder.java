package io.github.piotr_janczukowicz.github.webhook.packageevents;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataBuilder {

    private GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataId id;
    private String name;
    private GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValue value;

    private GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataBuilder() {}

    public static GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataBuilder builder() {
        return new GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataBuilder();
    }

    public static GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataBuilder builder(final GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadata from) {
        return new GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataBuilder()
                .id(from.id())
                .name(from.name())
                .value(from.value());
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataBuilder id(final GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataId id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataBuilder value(final GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValue value) {
        this.value = value;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadata build() {
        return new GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadata(id, name, value);
    }
}
