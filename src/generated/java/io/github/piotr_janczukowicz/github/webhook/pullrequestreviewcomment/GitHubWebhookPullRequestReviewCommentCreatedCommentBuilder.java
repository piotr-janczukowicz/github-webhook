package io.github.piotr_janczukowicz.github.webhook.pullrequestreviewcomment;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAuthorAssociation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestReviewCommentLinks;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestReviewCommentSide;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestReviewCommentSubjectType;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookReactions;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;

@Generated
public final class GitHubWebhookPullRequestReviewCommentCreatedCommentBuilder {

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
    private Integer originalLine;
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

    private GitHubWebhookPullRequestReviewCommentCreatedCommentBuilder() {}

    public static GitHubWebhookPullRequestReviewCommentCreatedCommentBuilder builder() {
        return new GitHubWebhookPullRequestReviewCommentCreatedCommentBuilder();
    }

    public static GitHubWebhookPullRequestReviewCommentCreatedCommentBuilder builder(final GitHubWebhookPullRequestReviewCommentCreatedComment from) {
        return new GitHubWebhookPullRequestReviewCommentCreatedCommentBuilder()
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

    public GitHubWebhookPullRequestReviewCommentCreatedCommentBuilder links(final GitHubWebhookPullRequestReviewCommentLinks links) {
        this.links = links;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedCommentBuilder authorAssociation(final GitHubWebhookIssueAuthorAssociation authorAssociation) {
        this.authorAssociation = authorAssociation;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedCommentBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedCommentBuilder commitId(final String commitId) {
        this.commitId = commitId;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedCommentBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedCommentBuilder diffHunk(final String diffHunk) {
        this.diffHunk = diffHunk;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedCommentBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedCommentBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedCommentBuilder inReplyToId(final Long inReplyToId) {
        this.inReplyToId = inReplyToId;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedCommentBuilder line(final Integer line) {
        this.line = line;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedCommentBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedCommentBuilder originalCommitId(final String originalCommitId) {
        this.originalCommitId = originalCommitId;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedCommentBuilder originalLine(final Integer originalLine) {
        this.originalLine = originalLine;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedCommentBuilder originalPosition(final int originalPosition) {
        this.originalPosition = originalPosition;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedCommentBuilder originalStartLine(final Integer originalStartLine) {
        this.originalStartLine = originalStartLine;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedCommentBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedCommentBuilder position(final Integer position) {
        this.position = position;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedCommentBuilder pullRequestReviewId(final Long pullRequestReviewId) {
        this.pullRequestReviewId = pullRequestReviewId;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedCommentBuilder pullRequestUrl(final String pullRequestUrl) {
        this.pullRequestUrl = pullRequestUrl;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedCommentBuilder reactions(final GitHubWebhookReactions reactions) {
        this.reactions = reactions;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedCommentBuilder side(final GitHubWebhookPullRequestReviewCommentSide side) {
        this.side = side;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedCommentBuilder startLine(final Integer startLine) {
        this.startLine = startLine;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedCommentBuilder startSide(final GitHubWebhookPullRequestReviewCommentSide startSide) {
        this.startSide = startSide;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedCommentBuilder subjectType(final GitHubWebhookPullRequestReviewCommentSubjectType subjectType) {
        this.subjectType = subjectType;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedCommentBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedCommentBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedCommentBuilder user(final GitHubWebhookUser user) {
        this.user = user;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedComment build() {
        return new GitHubWebhookPullRequestReviewCommentCreatedComment(links, authorAssociation, body, commitId, createdAt, diffHunk, htmlUrl, id, inReplyToId, line, nodeId, originalCommitId, originalLine, originalPosition, originalStartLine, path, position, pullRequestReviewId, pullRequestUrl, reactions, side, startLine, startSide, subjectType, updatedAt, url, user);
    }
}
