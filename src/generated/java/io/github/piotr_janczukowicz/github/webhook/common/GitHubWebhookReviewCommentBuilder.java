package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubWebhookReviewCommentBuilder {

    private GitHubWebhookPullRequestReviewCommentLinks links;
    private GitHubWebhookIssueAuthorAssociation authorAssociation;
    private String body;
    private String commitId;
    private Instant createdAt;
    private String diffHunk;
    private String htmlUrl;
    private long id;
    private Long inReplyToId;
    private Integer line;
    private String nodeId;
    private String originalCommitId;
    private int originalLine;
    private int originalPosition;
    private Integer originalStartLine;
    private String path;
    private Integer position;
    private Long pullRequestReviewId;
    private String pullRequestUrl;
    private GitHubWebhookReactions reactions;
    private GitHubWebhookPullRequestReviewCommentSide side;
    private Integer startLine;
    private GitHubWebhookPullRequestReviewCommentSide startSide;
    private GitHubWebhookPullRequestReviewCommentSubjectType subjectType;
    private Instant updatedAt;
    private String url;
    private GitHubWebhookUser user;

    private GitHubWebhookReviewCommentBuilder() {}

    public static GitHubWebhookReviewCommentBuilder builder() {
        return new GitHubWebhookReviewCommentBuilder();
    }

    public static GitHubWebhookReviewCommentBuilder builder(final GitHubWebhookReviewComment from) {
        return new GitHubWebhookReviewCommentBuilder()
                .links(from.links())
                .authorAssociation(from.authorAssociation())
                .body(from.body())
                .commitId(from.commitId())
                .createdAt(from.createdAt())
                .diffHunk(from.diffHunk())
                .htmlUrl(from.htmlUrl())
                .id(from.id())
                .inReplyToId(from.inReplyToId())
                .line(from.line())
                .nodeId(from.nodeId())
                .originalCommitId(from.originalCommitId())
                .originalLine(from.originalLine())
                .originalPosition(from.originalPosition())
                .originalStartLine(from.originalStartLine())
                .path(from.path())
                .position(from.position())
                .pullRequestReviewId(from.pullRequestReviewId())
                .pullRequestUrl(from.pullRequestUrl())
                .reactions(from.reactions())
                .side(from.side())
                .startLine(from.startLine())
                .startSide(from.startSide())
                .subjectType(from.subjectType())
                .updatedAt(from.updatedAt())
                .url(from.url())
                .user(from.user());
    }

    public GitHubWebhookReviewCommentBuilder links(final GitHubWebhookPullRequestReviewCommentLinks links) {
        this.links = links;
        return this;
    }

    public GitHubWebhookReviewCommentBuilder authorAssociation(final GitHubWebhookIssueAuthorAssociation authorAssociation) {
        this.authorAssociation = authorAssociation;
        return this;
    }

    public GitHubWebhookReviewCommentBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubWebhookReviewCommentBuilder commitId(final String commitId) {
        this.commitId = commitId;
        return this;
    }

    public GitHubWebhookReviewCommentBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookReviewCommentBuilder diffHunk(final String diffHunk) {
        this.diffHunk = diffHunk;
        return this;
    }

    public GitHubWebhookReviewCommentBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookReviewCommentBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookReviewCommentBuilder inReplyToId(final Long inReplyToId) {
        this.inReplyToId = inReplyToId;
        return this;
    }

    public GitHubWebhookReviewCommentBuilder line(final Integer line) {
        this.line = line;
        return this;
    }

    public GitHubWebhookReviewCommentBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookReviewCommentBuilder originalCommitId(final String originalCommitId) {
        this.originalCommitId = originalCommitId;
        return this;
    }

    public GitHubWebhookReviewCommentBuilder originalLine(final int originalLine) {
        this.originalLine = originalLine;
        return this;
    }

    public GitHubWebhookReviewCommentBuilder originalPosition(final int originalPosition) {
        this.originalPosition = originalPosition;
        return this;
    }

    public GitHubWebhookReviewCommentBuilder originalStartLine(final Integer originalStartLine) {
        this.originalStartLine = originalStartLine;
        return this;
    }

    public GitHubWebhookReviewCommentBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubWebhookReviewCommentBuilder position(final Integer position) {
        this.position = position;
        return this;
    }

    public GitHubWebhookReviewCommentBuilder pullRequestReviewId(final Long pullRequestReviewId) {
        this.pullRequestReviewId = pullRequestReviewId;
        return this;
    }

    public GitHubWebhookReviewCommentBuilder pullRequestUrl(final String pullRequestUrl) {
        this.pullRequestUrl = pullRequestUrl;
        return this;
    }

    public GitHubWebhookReviewCommentBuilder reactions(final GitHubWebhookReactions reactions) {
        this.reactions = reactions;
        return this;
    }

    public GitHubWebhookReviewCommentBuilder side(final GitHubWebhookPullRequestReviewCommentSide side) {
        this.side = side;
        return this;
    }

    public GitHubWebhookReviewCommentBuilder startLine(final Integer startLine) {
        this.startLine = startLine;
        return this;
    }

    public GitHubWebhookReviewCommentBuilder startSide(final GitHubWebhookPullRequestReviewCommentSide startSide) {
        this.startSide = startSide;
        return this;
    }

    public GitHubWebhookReviewCommentBuilder subjectType(final GitHubWebhookPullRequestReviewCommentSubjectType subjectType) {
        this.subjectType = subjectType;
        return this;
    }

    public GitHubWebhookReviewCommentBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookReviewCommentBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookReviewCommentBuilder user(final GitHubWebhookUser user) {
        this.user = user;
        return this;
    }

    public GitHubWebhookReviewComment build() {
        return new GitHubWebhookReviewComment(links, authorAssociation, body, commitId, createdAt, diffHunk, htmlUrl, id, inReplyToId, line, nodeId, originalCommitId, originalLine, originalPosition, originalStartLine, path, position, pullRequestReviewId, pullRequestUrl, reactions, side, startLine, startSide, subjectType, updatedAt, url, user);
    }
}
