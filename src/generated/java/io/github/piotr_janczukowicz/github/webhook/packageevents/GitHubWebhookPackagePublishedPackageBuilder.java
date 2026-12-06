package io.github.piotr_janczukowicz.github.webhook.packageevents;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;

@Generated
public final class GitHubWebhookPackagePublishedPackageBuilder {

    private Instant createdAt;
    private String description;
    private String ecosystem;
    private String htmlUrl;
    private long id;
    private String name;
    private String namespace;
    private GitHubWebhookUser owner;
    private String packageType;
    private GitHubWebhookPackagePublishedPackagePackageVersion packageVersion;
    private GitHubWebhookPackageUpdatedPackageRegistry registry;
    private Instant updatedAt;

    private GitHubWebhookPackagePublishedPackageBuilder() {}

    public static GitHubWebhookPackagePublishedPackageBuilder builder() {
        return new GitHubWebhookPackagePublishedPackageBuilder();
    }

    public static GitHubWebhookPackagePublishedPackageBuilder builder(final GitHubWebhookPackagePublishedPackage from) {
        return new GitHubWebhookPackagePublishedPackageBuilder()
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

    public GitHubWebhookPackagePublishedPackageBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookPackagePublishedPackageBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookPackagePublishedPackageBuilder ecosystem(final String ecosystem) {
        this.ecosystem = ecosystem;
        return this;
    }

    public GitHubWebhookPackagePublishedPackageBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookPackagePublishedPackageBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookPackagePublishedPackageBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookPackagePublishedPackageBuilder namespace(final String namespace) {
        this.namespace = namespace;
        return this;
    }

    public GitHubWebhookPackagePublishedPackageBuilder owner(final GitHubWebhookUser owner) {
        this.owner = owner;
        return this;
    }

    public GitHubWebhookPackagePublishedPackageBuilder packageType(final String packageType) {
        this.packageType = packageType;
        return this;
    }

    public GitHubWebhookPackagePublishedPackageBuilder packageVersion(final GitHubWebhookPackagePublishedPackagePackageVersion packageVersion) {
        this.packageVersion = packageVersion;
        return this;
    }

    public GitHubWebhookPackagePublishedPackageBuilder registry(final GitHubWebhookPackageUpdatedPackageRegistry registry) {
        this.registry = registry;
        return this;
    }

    public GitHubWebhookPackagePublishedPackageBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookPackagePublishedPackage build() {
        return new GitHubWebhookPackagePublishedPackage(createdAt, description, ecosystem, htmlUrl, id, name, namespace, owner, packageType, packageVersion, registry, updatedAt);
    }
}
