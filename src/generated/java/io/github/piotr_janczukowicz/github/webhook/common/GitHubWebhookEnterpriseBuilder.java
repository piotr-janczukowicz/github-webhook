package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubWebhookEnterpriseBuilder {

    private String description;
    private String htmlUrl;
    private String websiteUrl;
    private long id;
    private String nodeId;
    private String name;
    private String slug;
    private Instant createdAt;
    private Instant updatedAt;
    private String avatarUrl;

    private GitHubWebhookEnterpriseBuilder() {}

    public static GitHubWebhookEnterpriseBuilder builder() {
        return new GitHubWebhookEnterpriseBuilder();
    }

    public static GitHubWebhookEnterpriseBuilder builder(final GitHubWebhookEnterprise from) {
        return new GitHubWebhookEnterpriseBuilder()
                .description(from.description())
                .htmlUrl(from.htmlUrl())
                .websiteUrl(from.websiteUrl())
                .id(from.id())
                .nodeId(from.nodeId())
                .name(from.name())
                .slug(from.slug())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .avatarUrl(from.avatarUrl());
    }

    public GitHubWebhookEnterpriseBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookEnterpriseBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookEnterpriseBuilder websiteUrl(final String websiteUrl) {
        this.websiteUrl = websiteUrl;
        return this;
    }

    public GitHubWebhookEnterpriseBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookEnterpriseBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookEnterpriseBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookEnterpriseBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitHubWebhookEnterpriseBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookEnterpriseBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookEnterpriseBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitHubWebhookEnterprise build() {
        return new GitHubWebhookEnterprise(description, htmlUrl, websiteUrl, id, nodeId, name, slug, createdAt, updatedAt, avatarUrl);
    }
}
