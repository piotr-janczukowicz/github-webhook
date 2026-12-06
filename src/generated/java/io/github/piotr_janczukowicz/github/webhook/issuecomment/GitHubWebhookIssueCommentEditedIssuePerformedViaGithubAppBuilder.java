package io.github.piotr_janczukowicz.github.webhook.issuecomment;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueCommentCreatedIssuePerformedViaGithubAppEvent;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissions;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppBuilder {

    private Instant createdAt;
    private String description;
    private List<GitHubWebhookIssueCommentCreatedIssuePerformedViaGithubAppEvent> events;
    private String externalUrl;
    private String htmlUrl;
    private Long id;
    private String name;
    private String nodeId;
    private GitHubWebhookUser owner;
    private GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissions permissions;
    private String slug;
    private Instant updatedAt;

    private GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppBuilder() {}

    public static GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppBuilder builder() {
        return new GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppBuilder();
    }

    public static GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppBuilder builder(final GitHubWebhookIssueCommentEditedIssuePerformedViaGithubApp from) {
        return new GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppBuilder()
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

    public GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppBuilder events(final List<GitHubWebhookIssueCommentCreatedIssuePerformedViaGithubAppEvent> events) {
        this.events = events;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppBuilder externalUrl(final String externalUrl) {
        this.externalUrl = externalUrl;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppBuilder owner(final GitHubWebhookUser owner) {
        this.owner = owner;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppBuilder permissions(final GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissions permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssuePerformedViaGithubApp build() {
        return new GitHubWebhookIssueCommentEditedIssuePerformedViaGithubApp(createdAt, description, events, externalUrl, htmlUrl, id, name, nodeId, owner, permissions, slug, updatedAt);
    }
}
