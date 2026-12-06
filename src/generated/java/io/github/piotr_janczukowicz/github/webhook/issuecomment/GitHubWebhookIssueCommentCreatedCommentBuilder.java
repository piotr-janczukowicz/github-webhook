package io.github.piotr_janczukowicz.github.webhook.issuecomment;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIntegration;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAuthorAssociation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMinimizedIssueComment;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPinnedIssueComment;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookReactions;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;

@Generated
public final class GitHubWebhookIssueCommentCreatedCommentBuilder {

    private GitHubWebhookIssueAuthorAssociation authorAssociation;
    private String body;
    private Instant createdAt;
    private String htmlUrl;
    private long id;
    private String issueUrl;
    private String nodeId;
    private GitHubWebhookIntegration performedViaGithubApp;
    private GitHubWebhookReactions reactions;
    private Instant updatedAt;
    private String url;
    private GitHubWebhookPinnedIssueComment pin;
    private GitHubWebhookMinimizedIssueComment minimized;
    private GitHubWebhookUser user;

    private GitHubWebhookIssueCommentCreatedCommentBuilder() {}

    public static GitHubWebhookIssueCommentCreatedCommentBuilder builder() {
        return new GitHubWebhookIssueCommentCreatedCommentBuilder();
    }

    public static GitHubWebhookIssueCommentCreatedCommentBuilder builder(final GitHubWebhookIssueCommentCreatedComment from) {
        return new GitHubWebhookIssueCommentCreatedCommentBuilder()
                .authorAssociation(from.authorAssociation())
                .body(from.body())
                .createdAt(from.createdAt())
                .htmlUrl(from.htmlUrl())
                .id(from.id())
                .issueUrl(from.issueUrl())
                .nodeId(from.nodeId())
                .performedViaGithubApp(from.performedViaGithubApp())
                .reactions(from.reactions())
                .updatedAt(from.updatedAt())
                .url(from.url())
                .pin(from.pin())
                .minimized(from.minimized())
                .user(from.user());
    }

    public GitHubWebhookIssueCommentCreatedCommentBuilder authorAssociation(final GitHubWebhookIssueAuthorAssociation authorAssociation) {
        this.authorAssociation = authorAssociation;
        return this;
    }

    public GitHubWebhookIssueCommentCreatedCommentBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubWebhookIssueCommentCreatedCommentBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookIssueCommentCreatedCommentBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookIssueCommentCreatedCommentBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookIssueCommentCreatedCommentBuilder issueUrl(final String issueUrl) {
        this.issueUrl = issueUrl;
        return this;
    }

    public GitHubWebhookIssueCommentCreatedCommentBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookIssueCommentCreatedCommentBuilder performedViaGithubApp(final GitHubWebhookIntegration performedViaGithubApp) {
        this.performedViaGithubApp = performedViaGithubApp;
        return this;
    }

    public GitHubWebhookIssueCommentCreatedCommentBuilder reactions(final GitHubWebhookReactions reactions) {
        this.reactions = reactions;
        return this;
    }

    public GitHubWebhookIssueCommentCreatedCommentBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookIssueCommentCreatedCommentBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookIssueCommentCreatedCommentBuilder pin(final GitHubWebhookPinnedIssueComment pin) {
        this.pin = pin;
        return this;
    }

    public GitHubWebhookIssueCommentCreatedCommentBuilder minimized(final GitHubWebhookMinimizedIssueComment minimized) {
        this.minimized = minimized;
        return this;
    }

    public GitHubWebhookIssueCommentCreatedCommentBuilder user(final GitHubWebhookUser user) {
        this.user = user;
        return this;
    }

    public GitHubWebhookIssueCommentCreatedComment build() {
        return new GitHubWebhookIssueCommentCreatedComment(authorAssociation, body, createdAt, htmlUrl, id, issueUrl, nodeId, performedViaGithubApp, reactions, updatedAt, url, pin, minimized, user);
    }
}
