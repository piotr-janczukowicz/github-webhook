package io.github.piotr_janczukowicz.github.webhook.discussion;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAuthorAssociation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookReactions;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;

@Generated
public final class GitHubWebhookDiscussionAnsweredAnswerBuilder {

    private GitHubWebhookIssueAuthorAssociation authorAssociation;
    private String body;
    private int childCommentCount;
    private Instant createdAt;
    private long discussionId;
    private String htmlUrl;
    private long id;
    private String nodeId;
    private GitHubWebhookReactions reactions;
    private String repositoryUrl;
    private Instant updatedAt;
    private GitHubWebhookUser user;

    private GitHubWebhookDiscussionAnsweredAnswerBuilder() {}

    public static GitHubWebhookDiscussionAnsweredAnswerBuilder builder() {
        return new GitHubWebhookDiscussionAnsweredAnswerBuilder();
    }

    public static GitHubWebhookDiscussionAnsweredAnswerBuilder builder(final GitHubWebhookDiscussionAnsweredAnswer from) {
        return new GitHubWebhookDiscussionAnsweredAnswerBuilder()
                .authorAssociation(from.authorAssociation())
                .body(from.body())
                .childCommentCount(from.childCommentCount())
                .createdAt(from.createdAt())
                .discussionId(from.discussionId())
                .htmlUrl(from.htmlUrl())
                .id(from.id())
                .nodeId(from.nodeId())
                .reactions(from.reactions())
                .repositoryUrl(from.repositoryUrl())
                .updatedAt(from.updatedAt())
                .user(from.user());
    }

    public GitHubWebhookDiscussionAnsweredAnswerBuilder authorAssociation(final GitHubWebhookIssueAuthorAssociation authorAssociation) {
        this.authorAssociation = authorAssociation;
        return this;
    }

    public GitHubWebhookDiscussionAnsweredAnswerBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubWebhookDiscussionAnsweredAnswerBuilder childCommentCount(final int childCommentCount) {
        this.childCommentCount = childCommentCount;
        return this;
    }

    public GitHubWebhookDiscussionAnsweredAnswerBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookDiscussionAnsweredAnswerBuilder discussionId(final long discussionId) {
        this.discussionId = discussionId;
        return this;
    }

    public GitHubWebhookDiscussionAnsweredAnswerBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookDiscussionAnsweredAnswerBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookDiscussionAnsweredAnswerBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookDiscussionAnsweredAnswerBuilder reactions(final GitHubWebhookReactions reactions) {
        this.reactions = reactions;
        return this;
    }

    public GitHubWebhookDiscussionAnsweredAnswerBuilder repositoryUrl(final String repositoryUrl) {
        this.repositoryUrl = repositoryUrl;
        return this;
    }

    public GitHubWebhookDiscussionAnsweredAnswerBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookDiscussionAnsweredAnswerBuilder user(final GitHubWebhookUser user) {
        this.user = user;
        return this;
    }

    public GitHubWebhookDiscussionAnsweredAnswer build() {
        return new GitHubWebhookDiscussionAnsweredAnswer(authorAssociation, body, childCommentCount, createdAt, discussionId, htmlUrl, id, nodeId, reactions, repositoryUrl, updatedAt, user);
    }
}
