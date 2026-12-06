package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubWebhookDiscussionBuilder {

    private String activeLockReason;
    private Instant answerChosenAt;
    private GitHubWebhookUser answerChosenBy;
    private String answerHtmlUrl;
    private GitHubWebhookIssueAuthorAssociation authorAssociation;
    private String body;
    private GitHubWebhookDiscussionCategory category;
    private int comments;
    private Instant createdAt;
    private String htmlUrl;
    private long id;
    private boolean locked;
    private String nodeId;
    private int number;
    private GitHubWebhookReactions reactions;
    private String repositoryUrl;
    private GitHubWebhookDiscussionState state;
    private GitHubWebhookDiscussionStateReason stateReason;
    private String timelineUrl;
    private String title;
    private Instant updatedAt;
    private GitHubWebhookUser user;
    private List<GitHubWebhookPullRequestLabeledLabel> labels;

    private GitHubWebhookDiscussionBuilder() {}

    public static GitHubWebhookDiscussionBuilder builder() {
        return new GitHubWebhookDiscussionBuilder();
    }

    public static GitHubWebhookDiscussionBuilder builder(final GitHubWebhookDiscussion from) {
        return new GitHubWebhookDiscussionBuilder()
                .activeLockReason(from.activeLockReason())
                .answerChosenAt(from.answerChosenAt())
                .answerChosenBy(from.answerChosenBy())
                .answerHtmlUrl(from.answerHtmlUrl())
                .authorAssociation(from.authorAssociation())
                .body(from.body())
                .category(from.category())
                .comments(from.comments())
                .createdAt(from.createdAt())
                .htmlUrl(from.htmlUrl())
                .id(from.id())
                .locked(from.locked())
                .nodeId(from.nodeId())
                .number(from.number())
                .reactions(from.reactions())
                .repositoryUrl(from.repositoryUrl())
                .state(from.state())
                .stateReason(from.stateReason())
                .timelineUrl(from.timelineUrl())
                .title(from.title())
                .updatedAt(from.updatedAt())
                .user(from.user())
                .labels(from.labels());
    }

    public GitHubWebhookDiscussionBuilder activeLockReason(final String activeLockReason) {
        this.activeLockReason = activeLockReason;
        return this;
    }

    public GitHubWebhookDiscussionBuilder answerChosenAt(final Instant answerChosenAt) {
        this.answerChosenAt = answerChosenAt;
        return this;
    }

    public GitHubWebhookDiscussionBuilder answerChosenBy(final GitHubWebhookUser answerChosenBy) {
        this.answerChosenBy = answerChosenBy;
        return this;
    }

    public GitHubWebhookDiscussionBuilder answerHtmlUrl(final String answerHtmlUrl) {
        this.answerHtmlUrl = answerHtmlUrl;
        return this;
    }

    public GitHubWebhookDiscussionBuilder authorAssociation(final GitHubWebhookIssueAuthorAssociation authorAssociation) {
        this.authorAssociation = authorAssociation;
        return this;
    }

    public GitHubWebhookDiscussionBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubWebhookDiscussionBuilder category(final GitHubWebhookDiscussionCategory category) {
        this.category = category;
        return this;
    }

    public GitHubWebhookDiscussionBuilder comments(final int comments) {
        this.comments = comments;
        return this;
    }

    public GitHubWebhookDiscussionBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookDiscussionBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookDiscussionBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookDiscussionBuilder locked(final boolean locked) {
        this.locked = locked;
        return this;
    }

    public GitHubWebhookDiscussionBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookDiscussionBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookDiscussionBuilder reactions(final GitHubWebhookReactions reactions) {
        this.reactions = reactions;
        return this;
    }

    public GitHubWebhookDiscussionBuilder repositoryUrl(final String repositoryUrl) {
        this.repositoryUrl = repositoryUrl;
        return this;
    }

    public GitHubWebhookDiscussionBuilder state(final GitHubWebhookDiscussionState state) {
        this.state = state;
        return this;
    }

    public GitHubWebhookDiscussionBuilder stateReason(final GitHubWebhookDiscussionStateReason stateReason) {
        this.stateReason = stateReason;
        return this;
    }

    public GitHubWebhookDiscussionBuilder timelineUrl(final String timelineUrl) {
        this.timelineUrl = timelineUrl;
        return this;
    }

    public GitHubWebhookDiscussionBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubWebhookDiscussionBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookDiscussionBuilder user(final GitHubWebhookUser user) {
        this.user = user;
        return this;
    }

    public GitHubWebhookDiscussionBuilder labels(final List<GitHubWebhookPullRequestLabeledLabel> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubWebhookDiscussion build() {
        return new GitHubWebhookDiscussion(activeLockReason, answerChosenAt, answerChosenBy, answerHtmlUrl, authorAssociation, body, category, comments, createdAt, htmlUrl, id, locked, nodeId, number, reactions, repositoryUrl, state, stateReason, timelineUrl, title, updatedAt, user, labels);
    }
}
