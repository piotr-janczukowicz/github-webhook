package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNugetMetadataBuilder {

    private GitHubWebhookNugetMetadataId id;
    private String name;
    private GitHubWebhookNugetMetadataValue value;

    private GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNugetMetadataBuilder() {}

    public static GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNugetMetadataBuilder builder() {
        return new GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNugetMetadataBuilder();
    }

    public static GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNugetMetadataBuilder builder(final GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNugetMetadata from) {
        return new GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNugetMetadataBuilder()
                .id(from.id())
                .name(from.name())
                .value(from.value());
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNugetMetadataBuilder id(final GitHubWebhookNugetMetadataId id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNugetMetadataBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNugetMetadataBuilder value(final GitHubWebhookNugetMetadataValue value) {
        this.value = value;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNugetMetadata build() {
        return new GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNugetMetadata(id, name, value);
    }
}
