package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookPullRequestLinksBuilder {

    private GitHubWebhookLink comments;
    private GitHubWebhookLink commits;
    private GitHubWebhookLink statuses;
    private GitHubWebhookLink html;
    private GitHubWebhookLink issue;
    private GitHubWebhookLink reviewComments;
    private GitHubWebhookLink reviewComment;
    private GitHubWebhookLink self;

    private GitHubWebhookPullRequestLinksBuilder() {}

    public static GitHubWebhookPullRequestLinksBuilder builder() {
        return new GitHubWebhookPullRequestLinksBuilder();
    }

    public static GitHubWebhookPullRequestLinksBuilder builder(final GitHubWebhookPullRequestLinks from) {
        return new GitHubWebhookPullRequestLinksBuilder()
                .comments(from.comments())
                .commits(from.commits())
                .statuses(from.statuses())
                .html(from.html())
                .issue(from.issue())
                .reviewComments(from.reviewComments())
                .reviewComment(from.reviewComment())
                .self(from.self());
    }

    public GitHubWebhookPullRequestLinksBuilder comments(final GitHubWebhookLink comments) {
        this.comments = comments;
        return this;
    }

    public GitHubWebhookPullRequestLinksBuilder commits(final GitHubWebhookLink commits) {
        this.commits = commits;
        return this;
    }

    public GitHubWebhookPullRequestLinksBuilder statuses(final GitHubWebhookLink statuses) {
        this.statuses = statuses;
        return this;
    }

    public GitHubWebhookPullRequestLinksBuilder html(final GitHubWebhookLink html) {
        this.html = html;
        return this;
    }

    public GitHubWebhookPullRequestLinksBuilder issue(final GitHubWebhookLink issue) {
        this.issue = issue;
        return this;
    }

    public GitHubWebhookPullRequestLinksBuilder reviewComments(final GitHubWebhookLink reviewComments) {
        this.reviewComments = reviewComments;
        return this;
    }

    public GitHubWebhookPullRequestLinksBuilder reviewComment(final GitHubWebhookLink reviewComment) {
        this.reviewComment = reviewComment;
        return this;
    }

    public GitHubWebhookPullRequestLinksBuilder self(final GitHubWebhookLink self) {
        this.self = self;
        return this;
    }

    public GitHubWebhookPullRequestLinks build() {
        return new GitHubWebhookPullRequestLinks(comments, commits, statuses, html, issue, reviewComments, reviewComment, self);
    }
}
