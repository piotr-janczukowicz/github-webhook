package io.github.piotr_janczukowicz.github.webhook.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssuesLockedIssuePerformedViaGithubAppPermissions;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubWebhookIssuesLockedIssuePerformedViaGithubAppBuilder {

    private Instant createdAt;
    private String description;
    private List<GitHubWebhookIssuesLockedIssuePerformedViaGithubAppEvent> events;
    private String externalUrl;
    private String htmlUrl;
    private Long id;
    private String name;
    private String nodeId;
    private GitHubWebhookUser owner;
    private GitHubWebhookIssuesLockedIssuePerformedViaGithubAppPermissions permissions;
    private String slug;
    private Instant updatedAt;

    private GitHubWebhookIssuesLockedIssuePerformedViaGithubAppBuilder() {}

    public static GitHubWebhookIssuesLockedIssuePerformedViaGithubAppBuilder builder() {
        return new GitHubWebhookIssuesLockedIssuePerformedViaGithubAppBuilder();
    }

    public static GitHubWebhookIssuesLockedIssuePerformedViaGithubAppBuilder builder(final GitHubWebhookIssuesLockedIssuePerformedViaGithubApp from) {
        return new GitHubWebhookIssuesLockedIssuePerformedViaGithubAppBuilder()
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

    public GitHubWebhookIssuesLockedIssuePerformedViaGithubAppBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookIssuesLockedIssuePerformedViaGithubAppBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookIssuesLockedIssuePerformedViaGithubAppBuilder events(final List<GitHubWebhookIssuesLockedIssuePerformedViaGithubAppEvent> events) {
        this.events = events;
        return this;
    }

    public GitHubWebhookIssuesLockedIssuePerformedViaGithubAppBuilder externalUrl(final String externalUrl) {
        this.externalUrl = externalUrl;
        return this;
    }

    public GitHubWebhookIssuesLockedIssuePerformedViaGithubAppBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookIssuesLockedIssuePerformedViaGithubAppBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookIssuesLockedIssuePerformedViaGithubAppBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookIssuesLockedIssuePerformedViaGithubAppBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookIssuesLockedIssuePerformedViaGithubAppBuilder owner(final GitHubWebhookUser owner) {
        this.owner = owner;
        return this;
    }

    public GitHubWebhookIssuesLockedIssuePerformedViaGithubAppBuilder permissions(final GitHubWebhookIssuesLockedIssuePerformedViaGithubAppPermissions permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubWebhookIssuesLockedIssuePerformedViaGithubAppBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitHubWebhookIssuesLockedIssuePerformedViaGithubAppBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookIssuesLockedIssuePerformedViaGithubApp build() {
        return new GitHubWebhookIssuesLockedIssuePerformedViaGithubApp(createdAt, description, events, externalUrl, htmlUrl, id, name, nodeId, owner, permissions, slug, updatedAt);
    }
}
