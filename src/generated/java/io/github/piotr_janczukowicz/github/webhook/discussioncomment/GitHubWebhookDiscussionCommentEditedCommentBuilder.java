package io.github.piotr_janczukowicz.github.webhook.discussioncomment;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAuthorAssociation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookReactions;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;

@Generated
public final class GitHubWebhookDiscussionCommentEditedCommentBuilder {

    private GitHubWebhookIssueAuthorAssociation authorAssociation;
    private String body;
    private int childCommentCount;
    private Instant createdAt;
    private long discussionId;
    private String htmlUrl;
    private long id;
    private String nodeId;
    private Long parentId;
    private GitHubWebhookReactions reactions;
    private String repositoryUrl;
    private Instant updatedAt;
    private GitHubWebhookUser user;

    private GitHubWebhookDiscussionCommentEditedCommentBuilder() {}

    public static GitHubWebhookDiscussionCommentEditedCommentBuilder builder() {
        return new GitHubWebhookDiscussionCommentEditedCommentBuilder();
    }

    public static GitHubWebhookDiscussionCommentEditedCommentBuilder builder(final GitHubWebhookDiscussionCommentEditedComment from) {
        return new GitHubWebhookDiscussionCommentEditedCommentBuilder()
                .authorAssociation(from.authorAssociation())
                .body(from.body())
                .childCommentCount(from.childCommentCount())
                .createdAt(from.createdAt())
                .discussionId(from.discussionId())
                .htmlUrl(from.htmlUrl())
                .id(from.id())
                .nodeId(from.nodeId())
                .parentId(from.parentId())
                .reactions(from.reactions())
                .repositoryUrl(from.repositoryUrl())
                .updatedAt(from.updatedAt())
                .user(from.user());
    }

    public GitHubWebhookDiscussionCommentEditedCommentBuilder authorAssociation(final GitHubWebhookIssueAuthorAssociation authorAssociation) {
        this.authorAssociation = authorAssociation;
        return this;
    }

    public GitHubWebhookDiscussionCommentEditedCommentBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubWebhookDiscussionCommentEditedCommentBuilder childCommentCount(final int childCommentCount) {
        this.childCommentCount = childCommentCount;
        return this;
    }

    public GitHubWebhookDiscussionCommentEditedCommentBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookDiscussionCommentEditedCommentBuilder discussionId(final long discussionId) {
        this.discussionId = discussionId;
        return this;
    }

    public GitHubWebhookDiscussionCommentEditedCommentBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookDiscussionCommentEditedCommentBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookDiscussionCommentEditedCommentBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookDiscussionCommentEditedCommentBuilder parentId(final Long parentId) {
        this.parentId = parentId;
        return this;
    }

    public GitHubWebhookDiscussionCommentEditedCommentBuilder reactions(final GitHubWebhookReactions reactions) {
        this.reactions = reactions;
        return this;
    }

    public GitHubWebhookDiscussionCommentEditedCommentBuilder repositoryUrl(final String repositoryUrl) {
        this.repositoryUrl = repositoryUrl;
        return this;
    }

    public GitHubWebhookDiscussionCommentEditedCommentBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookDiscussionCommentEditedCommentBuilder user(final GitHubWebhookUser user) {
        this.user = user;
        return this;
    }

    public GitHubWebhookDiscussionCommentEditedComment build() {
        return new GitHubWebhookDiscussionCommentEditedComment(authorAssociation, body, childCommentCount, createdAt, discussionId, htmlUrl, id, nodeId, parentId, reactions, repositoryUrl, updatedAt, user);
    }
}
