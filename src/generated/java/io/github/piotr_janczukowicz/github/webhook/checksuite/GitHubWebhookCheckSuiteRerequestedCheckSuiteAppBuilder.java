package io.github.piotr_janczukowicz.github.webhook.checksuite;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubWebhookCheckSuiteRerequestedCheckSuiteAppBuilder {

    private Instant createdAt;
    private String description;
    private List<GitHubWebhookCheckSuiteRerequestedCheckSuiteAppEvent> events;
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

    private GitHubWebhookCheckSuiteRerequestedCheckSuiteAppBuilder() {}

    public static GitHubWebhookCheckSuiteRerequestedCheckSuiteAppBuilder builder() {
        return new GitHubWebhookCheckSuiteRerequestedCheckSuiteAppBuilder();
    }

    public static GitHubWebhookCheckSuiteRerequestedCheckSuiteAppBuilder builder(final GitHubWebhookCheckSuiteRerequestedCheckSuiteApp from) {
        return new GitHubWebhookCheckSuiteRerequestedCheckSuiteAppBuilder()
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

    public GitHubWebhookCheckSuiteRerequestedCheckSuiteAppBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookCheckSuiteRerequestedCheckSuiteAppBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookCheckSuiteRerequestedCheckSuiteAppBuilder events(final List<GitHubWebhookCheckSuiteRerequestedCheckSuiteAppEvent> events) {
        this.events = events;
        return this;
    }

    public GitHubWebhookCheckSuiteRerequestedCheckSuiteAppBuilder externalUrl(final String externalUrl) {
        this.externalUrl = externalUrl;
        return this;
    }

    public GitHubWebhookCheckSuiteRerequestedCheckSuiteAppBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookCheckSuiteRerequestedCheckSuiteAppBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookCheckSuiteRerequestedCheckSuiteAppBuilder clientId(final String clientId) {
        this.clientId = clientId;
        return this;
    }

    public GitHubWebhookCheckSuiteRerequestedCheckSuiteAppBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookCheckSuiteRerequestedCheckSuiteAppBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookCheckSuiteRerequestedCheckSuiteAppBuilder owner(final GitHubWebhookUser owner) {
        this.owner = owner;
        return this;
    }

    public GitHubWebhookCheckSuiteRerequestedCheckSuiteAppBuilder permissions(final GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissions permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubWebhookCheckSuiteRerequestedCheckSuiteAppBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitHubWebhookCheckSuiteRerequestedCheckSuiteAppBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookCheckSuiteRerequestedCheckSuiteApp build() {
        return new GitHubWebhookCheckSuiteRerequestedCheckSuiteApp(createdAt, description, events, externalUrl, htmlUrl, id, clientId, name, nodeId, owner, permissions, slug, updatedAt);
    }
}
