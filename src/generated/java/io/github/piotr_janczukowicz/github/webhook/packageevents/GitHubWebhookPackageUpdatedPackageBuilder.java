package io.github.piotr_janczukowicz.github.webhook.packageevents;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;

@Generated
public final class GitHubWebhookPackageUpdatedPackageBuilder {

    private Instant createdAt;
    private String description;
    private String ecosystem;
    private String htmlUrl;
    private long id;
    private String name;
    private String namespace;
    private GitHubWebhookUser owner;
    private String packageType;
    private GitHubWebhookPackageUpdatedPackagePackageVersion packageVersion;
    private GitHubWebhookPackageUpdatedPackageRegistry registry;
    private Instant updatedAt;

    private GitHubWebhookPackageUpdatedPackageBuilder() {}

    public static GitHubWebhookPackageUpdatedPackageBuilder builder() {
        return new GitHubWebhookPackageUpdatedPackageBuilder();
    }

    public static GitHubWebhookPackageUpdatedPackageBuilder builder(final GitHubWebhookPackageUpdatedPackage from) {
        return new GitHubWebhookPackageUpdatedPackageBuilder()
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

    public GitHubWebhookPackageUpdatedPackageBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackageBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackageBuilder ecosystem(final String ecosystem) {
        this.ecosystem = ecosystem;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackageBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackageBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackageBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackageBuilder namespace(final String namespace) {
        this.namespace = namespace;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackageBuilder owner(final GitHubWebhookUser owner) {
        this.owner = owner;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackageBuilder packageType(final String packageType) {
        this.packageType = packageType;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackageBuilder packageVersion(final GitHubWebhookPackageUpdatedPackagePackageVersion packageVersion) {
        this.packageVersion = packageVersion;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackageBuilder registry(final GitHubWebhookPackageUpdatedPackageRegistry registry) {
        this.registry = registry;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackageBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackage build() {
        return new GitHubWebhookPackageUpdatedPackage(createdAt, description, ecosystem, htmlUrl, id, name, namespace, owner, packageType, packageVersion, registry, updatedAt);
    }
}
