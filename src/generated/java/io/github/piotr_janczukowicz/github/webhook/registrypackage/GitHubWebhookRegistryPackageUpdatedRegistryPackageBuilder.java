package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.Map;

@Generated
public final class GitHubWebhookRegistryPackageUpdatedRegistryPackageBuilder {

    private Instant createdAt;
    private String ecosystem;
    private String htmlUrl;
    private long id;
    private String name;
    private String namespace;
    private GitHubWebhookRegistryPackageUpdatedRegistryPackageOwner owner;
    private String packageType;
    private GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersion packageVersion;
    private Map<String, Object> registry;
    private Instant updatedAt;

    private GitHubWebhookRegistryPackageUpdatedRegistryPackageBuilder() {}

    public static GitHubWebhookRegistryPackageUpdatedRegistryPackageBuilder builder() {
        return new GitHubWebhookRegistryPackageUpdatedRegistryPackageBuilder();
    }

    public static GitHubWebhookRegistryPackageUpdatedRegistryPackageBuilder builder(final GitHubWebhookRegistryPackageUpdatedRegistryPackage from) {
        return new GitHubWebhookRegistryPackageUpdatedRegistryPackageBuilder()
                .createdAt(from.createdAt())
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

    public GitHubWebhookRegistryPackageUpdatedRegistryPackageBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackageBuilder ecosystem(final String ecosystem) {
        this.ecosystem = ecosystem;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackageBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackageBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackageBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackageBuilder namespace(final String namespace) {
        this.namespace = namespace;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackageBuilder owner(final GitHubWebhookRegistryPackageUpdatedRegistryPackageOwner owner) {
        this.owner = owner;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackageBuilder packageType(final String packageType) {
        this.packageType = packageType;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackageBuilder packageVersion(final GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersion packageVersion) {
        this.packageVersion = packageVersion;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackageBuilder registry(final Map<String, Object> registry) {
        this.registry = registry;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackageBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackage build() {
        return new GitHubWebhookRegistryPackageUpdatedRegistryPackage(createdAt, ecosystem, htmlUrl, id, name, namespace, owner, packageType, packageVersion, registry, updatedAt);
    }
}
