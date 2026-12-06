package io.github.piotr_janczukowicz.github.webhook.commitcomment;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAuthorAssociation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookReactions;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;

@Generated
public final class GitHubWebhookCommitCommentCreatedCommentBuilder {

    private GitHubWebhookIssueAuthorAssociation authorAssociation;
    private String body;
    private String commitId;
    private Instant createdAt;
    private String htmlUrl;
    private long id;
    private Integer line;
    private String nodeId;
    private String path;
    private Integer position;
    private GitHubWebhookReactions reactions;
    private Instant updatedAt;
    private String url;
    private GitHubWebhookUser user;

    private GitHubWebhookCommitCommentCreatedCommentBuilder() {}

    public static GitHubWebhookCommitCommentCreatedCommentBuilder builder() {
        return new GitHubWebhookCommitCommentCreatedCommentBuilder();
    }

    public static GitHubWebhookCommitCommentCreatedCommentBuilder builder(final GitHubWebhookCommitCommentCreatedComment from) {
        return new GitHubWebhookCommitCommentCreatedCommentBuilder()
                .authorAssociation(from.authorAssociation())
                .body(from.body())
                .commitId(from.commitId())
                .createdAt(from.createdAt())
                .htmlUrl(from.htmlUrl())
                .id(from.id())
                .line(from.line())
                .nodeId(from.nodeId())
                .path(from.path())
                .position(from.position())
                .reactions(from.reactions())
                .updatedAt(from.updatedAt())
                .url(from.url())
                .user(from.user());
    }

    public GitHubWebhookCommitCommentCreatedCommentBuilder authorAssociation(final GitHubWebhookIssueAuthorAssociation authorAssociation) {
        this.authorAssociation = authorAssociation;
        return this;
    }

    public GitHubWebhookCommitCommentCreatedCommentBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubWebhookCommitCommentCreatedCommentBuilder commitId(final String commitId) {
        this.commitId = commitId;
        return this;
    }

    public GitHubWebhookCommitCommentCreatedCommentBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookCommitCommentCreatedCommentBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookCommitCommentCreatedCommentBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookCommitCommentCreatedCommentBuilder line(final Integer line) {
        this.line = line;
        return this;
    }

    public GitHubWebhookCommitCommentCreatedCommentBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookCommitCommentCreatedCommentBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubWebhookCommitCommentCreatedCommentBuilder position(final Integer position) {
        this.position = position;
        return this;
    }

    public GitHubWebhookCommitCommentCreatedCommentBuilder reactions(final GitHubWebhookReactions reactions) {
        this.reactions = reactions;
        return this;
    }

    public GitHubWebhookCommitCommentCreatedCommentBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookCommitCommentCreatedCommentBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookCommitCommentCreatedCommentBuilder user(final GitHubWebhookUser user) {
        this.user = user;
        return this;
    }

    public GitHubWebhookCommitCommentCreatedComment build() {
        return new GitHubWebhookCommitCommentCreatedComment(authorAssociation, body, commitId, createdAt, htmlUrl, id, line, nodeId, path, position, reactions, updatedAt, url, user);
    }
}
