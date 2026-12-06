package io.github.piotr_janczukowicz.github.webhook.deploymentstatus;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssuesLockedIssuePerformedViaGithubAppPermissions;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubWebhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubAppBuilder {

    private Instant createdAt;
    private String description;
    private List<GitHubWebhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubAppEvent> events;
    private String externalUrl;
    private String htmlUrl;
    private Long id;
    private String name;
    private String nodeId;
    private GitHubWebhookUser owner;
    private GitHubWebhookIssuesLockedIssuePerformedViaGithubAppPermissions permissions;
    private String slug;
    private Instant updatedAt;

    private GitHubWebhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubAppBuilder() {}

    public static GitHubWebhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubAppBuilder builder() {
        return new GitHubWebhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubAppBuilder();
    }

    public static GitHubWebhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubAppBuilder builder(final GitHubWebhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubApp from) {
        return new GitHubWebhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubAppBuilder()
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

    public GitHubWebhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubAppBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubAppBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubAppBuilder events(final List<GitHubWebhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubAppEvent> events) {
        this.events = events;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubAppBuilder externalUrl(final String externalUrl) {
        this.externalUrl = externalUrl;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubAppBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubAppBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubAppBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubAppBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubAppBuilder owner(final GitHubWebhookUser owner) {
        this.owner = owner;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubAppBuilder permissions(final GitHubWebhookIssuesLockedIssuePerformedViaGithubAppPermissions permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubAppBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubAppBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubApp build() {
        return new GitHubWebhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubApp(createdAt, description, events, externalUrl, htmlUrl, id, name, nodeId, owner, permissions, slug, updatedAt);
    }
}
