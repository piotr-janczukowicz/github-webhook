package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubWebhookIssuePerformedViaGithubAppBuilder {

    private Instant createdAt;
    private String description;
    private List<GitHubWebhookAppEvent> events;
    private String externalUrl;
    private String htmlUrl;
    private Long id;
    private String name;
    private String nodeId;
    private GitHubWebhookUser owner;
    private GitHubWebhookIssuesLockedIssuePerformedViaGithubAppPermissions permissions;
    private String slug;
    private Instant updatedAt;

    private GitHubWebhookIssuePerformedViaGithubAppBuilder() {}

    public static GitHubWebhookIssuePerformedViaGithubAppBuilder builder() {
        return new GitHubWebhookIssuePerformedViaGithubAppBuilder();
    }

    public static GitHubWebhookIssuePerformedViaGithubAppBuilder builder(final GitHubWebhookIssuePerformedViaGithubApp from) {
        return new GitHubWebhookIssuePerformedViaGithubAppBuilder()
                .createdAt(from.createdAt())
                .description(from.description())
                .events(from.events())
                .externalUrl(from.externalUrl())
                .htmlUrl(from.htmlUrl())
                .id(from.id())
                .name(from.name())
                .nodeId(from.nodeId())
                .owner(from.owner())
                .permissions(from.permissions())
                .slug(from.slug())
                .updatedAt(from.updatedAt());
    }

    public GitHubWebhookIssuePerformedViaGithubAppBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookIssuePerformedViaGithubAppBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookIssuePerformedViaGithubAppBuilder events(final List<GitHubWebhookAppEvent> events) {
        this.events = events;
        return this;
    }

    public GitHubWebhookIssuePerformedViaGithubAppBuilder externalUrl(final String externalUrl) {
        this.externalUrl = externalUrl;
        return this;
    }

    public GitHubWebhookIssuePerformedViaGithubAppBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookIssuePerformedViaGithubAppBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookIssuePerformedViaGithubAppBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookIssuePerformedViaGithubAppBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookIssuePerformedViaGithubAppBuilder owner(final GitHubWebhookUser owner) {
        this.owner = owner;
        return this;
    }

    public GitHubWebhookIssuePerformedViaGithubAppBuilder permissions(final GitHubWebhookIssuesLockedIssuePerformedViaGithubAppPermissions permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubWebhookIssuePerformedViaGithubAppBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitHubWebhookIssuePerformedViaGithubAppBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookIssuePerformedViaGithubApp build() {
        return new GitHubWebhookIssuePerformedViaGithubApp(createdAt, description, events, externalUrl, htmlUrl, id, name, nodeId, owner, permissions, slug, updatedAt);
    }
}
