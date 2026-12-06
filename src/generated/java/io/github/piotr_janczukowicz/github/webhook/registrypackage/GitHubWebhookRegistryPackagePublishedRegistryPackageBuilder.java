package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubWebhookRegistryPackagePublishedRegistryPackageBuilder {

    private Instant createdAt;
    private String description;
    private String ecosystem;
    private String htmlUrl;
    private long id;
    private String name;
    private String namespace;
    private GitHubWebhookRegistryPackageUpdatedRegistryPackageOwner owner;
    private String packageType;
    private GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersion packageVersion;
    private GitHubWebhookRegistryPackagePublishedRegistryPackageRegistry registry;
    private Instant updatedAt;

    private GitHubWebhookRegistryPackagePublishedRegistryPackageBuilder() {}

    public static GitHubWebhookRegistryPackagePublishedRegistryPackageBuilder builder() {
        return new GitHubWebhookRegistryPackagePublishedRegistryPackageBuilder();
    }

    public static GitHubWebhookRegistryPackagePublishedRegistryPackageBuilder builder(final GitHubWebhookRegistryPackagePublishedRegistryPackage from) {
        return new GitHubWebhookRegistryPackagePublishedRegistryPackageBuilder()
                .createdAt(from.createdAt())
                .description(from.description())
                .ecosystem(from.ecosystem())
                .htmlUrl(from.htmlUrl())
                .id(from.id())
                .name(from.name())
                .namespace(from.namespace())
                .owner(from.owner())
                .packageType(from.packageType())
                .packageVersion(from.packageVersion())
                .registry(from.registry())
                .updatedAt(from.updatedAt());
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackageBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackageBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackageBuilder ecosystem(final String ecosystem) {
        this.ecosystem = ecosystem;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackageBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackageBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackageBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackageBuilder namespace(final String namespace) {
        this.namespace = namespace;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackageBuilder owner(final GitHubWebhookRegistryPackageUpdatedRegistryPackageOwner owner) {
        this.owner = owner;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackageBuilder packageType(final String packageType) {
        this.packageType = packageType;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackageBuilder packageVersion(final GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersion packageVersion) {
        this.packageVersion = packageVersion;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackageBuilder registry(final GitHubWebhookRegistryPackagePublishedRegistryPackageRegistry registry) {
        this.registry = registry;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackageBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackage build() {
        return new GitHubWebhookRegistryPackagePublishedRegistryPackage(createdAt, description, ecosystem, htmlUrl, id, name, namespace, owner, packageType, packageVersion, registry, updatedAt);
    }
}
