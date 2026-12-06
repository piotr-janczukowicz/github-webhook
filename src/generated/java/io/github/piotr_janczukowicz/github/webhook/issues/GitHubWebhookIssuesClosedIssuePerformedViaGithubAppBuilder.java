package io.github.piotr_janczukowicz.github.webhook.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissions;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubWebhookIssuesClosedIssuePerformedViaGithubAppBuilder {

    private Instant createdAt;
    private String description;
    private List<GitHubWebhookIssuesClosedIssuePerformedViaGithubAppEvent> events;
    private String externalUrl;
    private String htmlUrl;
    private Long id;
    private String name;
    private String nodeId;
    private GitHubWebhookUser owner;
    private GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissions permissions;
    private String slug;
    private Instant updatedAt;

    private GitHubWebhookIssuesClosedIssuePerformedViaGithubAppBuilder() {}

    public static GitHubWebhookIssuesClosedIssuePerformedViaGithubAppBuilder builder() {
        return new GitHubWebhookIssuesClosedIssuePerformedViaGithubAppBuilder();
    }

    public static GitHubWebhookIssuesClosedIssuePerformedViaGithubAppBuilder builder(final GitHubWebhookIssuesClosedIssuePerformedViaGithubApp from) {
        return new GitHubWebhookIssuesClosedIssuePerformedViaGithubAppBuilder()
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

    public GitHubWebhookIssuesClosedIssuePerformedViaGithubAppBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookIssuesClosedIssuePerformedViaGithubAppBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookIssuesClosedIssuePerformedViaGithubAppBuilder events(final List<GitHubWebhookIssuesClosedIssuePerformedViaGithubAppEvent> events) {
        this.events = events;
        return this;
    }

    public GitHubWebhookIssuesClosedIssuePerformedViaGithubAppBuilder externalUrl(final String externalUrl) {
        this.externalUrl = externalUrl;
        return this;
    }

    public GitHubWebhookIssuesClosedIssuePerformedViaGithubAppBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookIssuesClosedIssuePerformedViaGithubAppBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookIssuesClosedIssuePerformedViaGithubAppBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookIssuesClosedIssuePerformedViaGithubAppBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookIssuesClosedIssuePerformedViaGithubAppBuilder owner(final GitHubWebhookUser owner) {
        this.owner = owner;
        return this;
    }

    public GitHubWebhookIssuesClosedIssuePerformedViaGithubAppBuilder permissions(final GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissions permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubWebhookIssuesClosedIssuePerformedViaGithubAppBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitHubWebhookIssuesClosedIssuePerformedViaGithubAppBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookIssuesClosedIssuePerformedViaGithubApp build() {
        return new GitHubWebhookIssuesClosedIssuePerformedViaGithubApp(createdAt, description, events, externalUrl, htmlUrl, id, name, nodeId, owner, permissions, slug, updatedAt);
    }
}
