package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubWebhookIntegrationBuilder {

    private long id;
    private String slug;
    private String nodeId;
    private String clientId;
    private GitHubWebhookIntegrationOwner owner;
    private String name;
    private String description;
    private String externalUrl;
    private String htmlUrl;
    private Instant createdAt;
    private Instant updatedAt;
    private GitHubWebhookIntegrationPermissions permissions;
    private List<String> events;
    private Integer installationsCount;

    private GitHubWebhookIntegrationBuilder() {}

    public static GitHubWebhookIntegrationBuilder builder() {
        return new GitHubWebhookIntegrationBuilder();
    }

    public static GitHubWebhookIntegrationBuilder builder(final GitHubWebhookIntegration from) {
        return new GitHubWebhookIntegrationBuilder()
                .id(from.id())
                .slug(from.slug())
                .nodeId(from.nodeId())
                .clientId(from.clientId())
                .owner(from.owner())
                .name(from.name())
                .description(from.description())
                .externalUrl(from.externalUrl())
                .htmlUrl(from.htmlUrl())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .permissions(from.permissions())
                .events(from.events())
                .installationsCount(from.installationsCount());
    }

    public GitHubWebhookIntegrationBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookIntegrationBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitHubWebhookIntegrationBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookIntegrationBuilder clientId(final String clientId) {
        this.clientId = clientId;
        return this;
    }

    public GitHubWebhookIntegrationBuilder owner(final GitHubWebhookIntegrationOwner owner) {
        this.owner = owner;
        return this;
    }

    public GitHubWebhookIntegrationBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookIntegrationBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookIntegrationBuilder externalUrl(final String externalUrl) {
        this.externalUrl = externalUrl;
        return this;
    }

    public GitHubWebhookIntegrationBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookIntegrationBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookIntegrationBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookIntegrationBuilder permissions(final GitHubWebhookIntegrationPermissions permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubWebhookIntegrationBuilder events(final List<String> events) {
        this.events = events;
        return this;
    }

    public GitHubWebhookIntegrationBuilder installationsCount(final Integer installationsCount) {
        this.installationsCount = installationsCount;
        return this;
    }

    public GitHubWebhookIntegration build() {
        return new GitHubWebhookIntegration(id, slug, nodeId, clientId, owner, name, description, externalUrl, htmlUrl, createdAt, updatedAt, permissions, events, installationsCount);
    }
}
