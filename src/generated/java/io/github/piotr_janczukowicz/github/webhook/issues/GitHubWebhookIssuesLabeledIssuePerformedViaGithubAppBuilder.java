package io.github.piotr_janczukowicz.github.webhook.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissions;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubWebhookIssuesLabeledIssuePerformedViaGithubAppBuilder {

    private Instant createdAt;
    private String description;
    private List<GitHubWebhookIssuesLabeledIssuePerformedViaGithubAppEvent> events;
    private String externalUrl;
    private String htmlUrl;
    private Long id;
    private String name;
    private String nodeId;
    private GitHubWebhookUser owner;
    private GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissions permissions;
    private String slug;
    private Instant updatedAt;

    private GitHubWebhookIssuesLabeledIssuePerformedViaGithubAppBuilder() {}

    public static GitHubWebhookIssuesLabeledIssuePerformedViaGithubAppBuilder builder() {
        return new GitHubWebhookIssuesLabeledIssuePerformedViaGithubAppBuilder();
    }

    public static GitHubWebhookIssuesLabeledIssuePerformedViaGithubAppBuilder builder(final GitHubWebhookIssuesLabeledIssuePerformedViaGithubApp from) {
        return new GitHubWebhookIssuesLabeledIssuePerformedViaGithubAppBuilder()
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

    public GitHubWebhookIssuesLabeledIssuePerformedViaGithubAppBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookIssuesLabeledIssuePerformedViaGithubAppBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookIssuesLabeledIssuePerformedViaGithubAppBuilder events(final List<GitHubWebhookIssuesLabeledIssuePerformedViaGithubAppEvent> events) {
        this.events = events;
        return this;
    }

    public GitHubWebhookIssuesLabeledIssuePerformedViaGithubAppBuilder externalUrl(final String externalUrl) {
        this.externalUrl = externalUrl;
        return this;
    }

    public GitHubWebhookIssuesLabeledIssuePerformedViaGithubAppBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookIssuesLabeledIssuePerformedViaGithubAppBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookIssuesLabeledIssuePerformedViaGithubAppBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookIssuesLabeledIssuePerformedViaGithubAppBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookIssuesLabeledIssuePerformedViaGithubAppBuilder owner(final GitHubWebhookUser owner) {
        this.owner = owner;
        return this;
    }

    public GitHubWebhookIssuesLabeledIssuePerformedViaGithubAppBuilder permissions(final GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissions permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubWebhookIssuesLabeledIssuePerformedViaGithubAppBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitHubWebhookIssuesLabeledIssuePerformedViaGithubAppBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookIssuesLabeledIssuePerformedViaGithubApp build() {
        return new GitHubWebhookIssuesLabeledIssuePerformedViaGithubApp(createdAt, description, events, externalUrl, htmlUrl, id, name, nodeId, owner, permissions, slug, updatedAt);
    }
}
