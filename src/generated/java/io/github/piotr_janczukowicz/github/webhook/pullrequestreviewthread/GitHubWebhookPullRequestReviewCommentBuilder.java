package io.github.piotr_janczukowicz.github.webhook.pullrequestreviewthread;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAssignee;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAuthorAssociation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestReviewCommentLinks;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestReviewCommentSide;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestReviewCommentSubjectType;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookReactions;
import java.time.Instant;

@Generated
public final class GitHubWebhookPullRequestReviewCommentBuilder {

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
    private GitHubWebhookIssueAssignee user;

    private GitHubWebhookPullRequestReviewCommentBuilder() {}

    public static GitHubWebhookPullRequestReviewCommentBuilder builder() {
        return new GitHubWebhookPullRequestReviewCommentBuilder();
    }

    public static GitHubWebhookPullRequestReviewCommentBuilder builder(final GitHubWebhookPullRequestReviewComment from) {
        return new GitHubWebhookPullRequestReviewCommentBuilder()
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

    public GitHubWebhookPullRequestReviewCommentBuilder links(final GitHubWebhookPullRequestReviewCommentLinks links) {
        this.links = links;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentBuilder authorAssociation(final GitHubWebhookIssueAuthorAssociation authorAssociation) {
        this.authorAssociation = authorAssociation;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentBuilder commitId(final String commitId) {
        this.commitId = commitId;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentBuilder diffHunk(final String diffHunk) {
        this.diffHunk = diffHunk;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentBuilder inReplyToId(final Long inReplyToId) {
        this.inReplyToId = inReplyToId;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentBuilder line(final Integer line) {
        this.line = line;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentBuilder originalCommitId(final String originalCommitId) {
        this.originalCommitId = originalCommitId;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentBuilder originalLine(final Integer originalLine) {
        this.originalLine = originalLine;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentBuilder originalPosition(final int originalPosition) {
        this.originalPosition = originalPosition;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentBuilder originalStartLine(final Integer originalStartLine) {
        this.originalStartLine = originalStartLine;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentBuilder position(final Integer position) {
        this.position = position;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentBuilder pullRequestReviewId(final Long pullRequestReviewId) {
        this.pullRequestReviewId = pullRequestReviewId;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentBuilder pullRequestUrl(final String pullRequestUrl) {
        this.pullRequestUrl = pullRequestUrl;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentBuilder reactions(final GitHubWebhookReactions reactions) {
        this.reactions = reactions;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentBuilder side(final GitHubWebhookPullRequestReviewCommentSide side) {
        this.side = side;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentBuilder startLine(final Integer startLine) {
        this.startLine = startLine;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentBuilder startSide(final GitHubWebhookPullRequestReviewCommentSide startSide) {
        this.startSide = startSide;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentBuilder subjectType(final GitHubWebhookPullRequestReviewCommentSubjectType subjectType) {
        this.subjectType = subjectType;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentBuilder user(final GitHubWebhookIssueAssignee user) {
        this.user = user;
        return this;
    }

    public GitHubWebhookPullRequestReviewComment build() {
        return new GitHubWebhookPullRequestReviewComment(links, authorAssociation, body, commitId, createdAt, diffHunk, htmlUrl, id, inReplyToId, line, nodeId, originalCommitId, originalLine, originalPosition, originalStartLine, path, position, pullRequestReviewId, pullRequestUrl, reactions, side, startLine, startSide, subjectType, updatedAt, url, user);
    }
}
