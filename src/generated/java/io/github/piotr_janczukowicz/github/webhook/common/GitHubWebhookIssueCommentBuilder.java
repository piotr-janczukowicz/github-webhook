package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubWebhookIssueCommentBuilder {

    private long id;
    private String nodeId;
    private String url;
    private String body;
    private String bodyText;
    private String bodyHtml;
    private String htmlUrl;
    private GitHubWebhookSimpleUser user;
    private Instant createdAt;
    private Instant updatedAt;
    private String issueUrl;
    private GitHubWebhookIssueAuthorAssociation authorAssociation;
    private GitHubWebhookIntegration performedViaGithubApp;
    private GitHubWebhookReactions reactions;
    private GitHubWebhookPinnedIssueComment pin;
    private GitHubWebhookMinimizedIssueComment minimized;

    private GitHubWebhookIssueCommentBuilder() {}

    public static GitHubWebhookIssueCommentBuilder builder() {
        return new GitHubWebhookIssueCommentBuilder();
    }

    public static GitHubWebhookIssueCommentBuilder builder(final GitHubWebhookIssueComment from) {
        return new GitHubWebhookIssueCommentBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .url(from.url())
                .body(from.body())
                .bodyText(from.bodyText())
                .bodyHtml(from.bodyHtml())
                .htmlUrl(from.htmlUrl())
                .user(from.user())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .issueUrl(from.issueUrl())
                .authorAssociation(from.authorAssociation())
                .performedViaGithubApp(from.performedViaGithubApp())
                .reactions(from.reactions())
                .pin(from.pin())
                .minimized(from.minimized());
    }

    public GitHubWebhookIssueCommentBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookIssueCommentBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookIssueCommentBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookIssueCommentBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubWebhookIssueCommentBuilder bodyText(final String bodyText) {
        this.bodyText = bodyText;
        return this;
    }

    public GitHubWebhookIssueCommentBuilder bodyHtml(final String bodyHtml) {
        this.bodyHtml = bodyHtml;
        return this;
    }

    public GitHubWebhookIssueCommentBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookIssueCommentBuilder user(final GitHubWebhookSimpleUser user) {
        this.user = user;
        return this;
    }

    public GitHubWebhookIssueCommentBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookIssueCommentBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookIssueCommentBuilder issueUrl(final String issueUrl) {
        this.issueUrl = issueUrl;
        return this;
    }

    public GitHubWebhookIssueCommentBuilder authorAssociation(final GitHubWebhookIssueAuthorAssociation authorAssociation) {
        this.authorAssociation = authorAssociation;
        return this;
    }

    public GitHubWebhookIssueCommentBuilder performedViaGithubApp(final GitHubWebhookIntegration performedViaGithubApp) {
        this.performedViaGithubApp = performedViaGithubApp;
        return this;
    }

    public GitHubWebhookIssueCommentBuilder reactions(final GitHubWebhookReactions reactions) {
        this.reactions = reactions;
        return this;
    }

    public GitHubWebhookIssueCommentBuilder pin(final GitHubWebhookPinnedIssueComment pin) {
        this.pin = pin;
        return this;
    }

    public GitHubWebhookIssueCommentBuilder minimized(final GitHubWebhookMinimizedIssueComment minimized) {
        this.minimized = minimized;
        return this;
    }

    public GitHubWebhookIssueComment build() {
        return new GitHubWebhookIssueComment(id, nodeId, url, body, bodyText, bodyHtml, htmlUrl, user, createdAt, updatedAt, issueUrl, authorAssociation, performedViaGithubApp, reactions, pin, minimized);
    }
}
