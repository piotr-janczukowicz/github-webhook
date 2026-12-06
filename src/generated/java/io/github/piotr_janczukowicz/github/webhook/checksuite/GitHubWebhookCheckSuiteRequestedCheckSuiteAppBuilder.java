package io.github.piotr_janczukowicz.github.webhook.checksuite;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubWebhookCheckSuiteRequestedCheckSuiteAppBuilder {

    private Instant createdAt;
    private String description;
    private List<GitHubWebhookCheckSuiteRequestedCheckSuiteAppEvent> events;
    private String externalUrl;
    private String htmlUrl;
    private Long id;
    private String clientId;
    private String name;
    private String nodeId;
    private GitHubWebhookUser owner;
    private GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissions permissions;
    private String slug;
    private Instant updatedAt;

    private GitHubWebhookCheckSuiteRequestedCheckSuiteAppBuilder() {}

    public static GitHubWebhookCheckSuiteRequestedCheckSuiteAppBuilder builder() {
        return new GitHubWebhookCheckSuiteRequestedCheckSuiteAppBuilder();
    }

    public static GitHubWebhookCheckSuiteRequestedCheckSuiteAppBuilder builder(final GitHubWebhookCheckSuiteRequestedCheckSuiteApp from) {
        return new GitHubWebhookCheckSuiteRequestedCheckSuiteAppBuilder()
                .createdAt(from.createdAt())
                .description(from.description())
                .events(from.events())
                .externalUrl(from.externalUrl())
                .htmlUrl(from.htmlUrl())
                .id(from.id())
                .clientId(from.clientId())
                .name(from.name())
                .nodeId(from.nodeId())
                .owner(from.owner())
                .permissions(from.permissions())
                .slug(from.slug())
                .updatedAt(from.updatedAt());
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppBuilder events(final List<GitHubWebhookCheckSuiteRequestedCheckSuiteAppEvent> events) {
        this.events = events;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppBuilder externalUrl(final String externalUrl) {
        this.externalUrl = externalUrl;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppBuilder clientId(final String clientId) {
        this.clientId = clientId;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppBuilder owner(final GitHubWebhookUser owner) {
        this.owner = owner;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppBuilder permissions(final GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissions permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteApp build() {
        return new GitHubWebhookCheckSuiteRequestedCheckSuiteApp(createdAt, description, events, externalUrl, htmlUrl, id, clientId, name, nodeId, owner, permissions, slug, updatedAt);
    }
}
