package io.github.piotr_janczukowicz.github.webhook.issuecomment;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIntegration;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAssignee;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAuthorAssociation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMinimizedIssueComment;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPinnedIssueComment;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookReactions;
import java.time.Instant;

@Generated
public final class GitHubWebhookIssueCommentBuilder {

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
    private GitHubWebhookIssueAssignee user;
    private GitHubWebhookPinnedIssueComment pin;
    private GitHubWebhookMinimizedIssueComment minimized;

    private GitHubWebhookIssueCommentBuilder() {}

    public static GitHubWebhookIssueCommentBuilder builder() {
        return new GitHubWebhookIssueCommentBuilder();
    }

    public static GitHubWebhookIssueCommentBuilder builder(final GitHubWebhookIssueComment from) {
        return new GitHubWebhookIssueCommentBuilder()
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
                .user(from.user())
                .pin(from.pin())
                .minimized(from.minimized());
    }

    public GitHubWebhookIssueCommentBuilder authorAssociation(final GitHubWebhookIssueAuthorAssociation authorAssociation) {
        this.authorAssociation = authorAssociation;
        return this;
    }

    public GitHubWebhookIssueCommentBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubWebhookIssueCommentBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookIssueCommentBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookIssueCommentBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookIssueCommentBuilder issueUrl(final String issueUrl) {
        this.issueUrl = issueUrl;
        return this;
    }

    public GitHubWebhookIssueCommentBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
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

    public GitHubWebhookIssueCommentBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookIssueCommentBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookIssueCommentBuilder user(final GitHubWebhookIssueAssignee user) {
        this.user = user;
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
        return new GitHubWebhookIssueComment(authorAssociation, body, createdAt, htmlUrl, id, issueUrl, nodeId, performedViaGithubApp, reactions, updatedAt, url, user, pin, minimized);
    }
}
