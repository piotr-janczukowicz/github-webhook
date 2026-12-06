package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookPullRequestReviewCommentLinksBuilder {

    private GitHubWebhookLink html;
    private GitHubWebhookLink pullRequest;
    private GitHubWebhookLink self;

    private GitHubWebhookPullRequestReviewCommentLinksBuilder() {}

    public static GitHubWebhookPullRequestReviewCommentLinksBuilder builder() {
        return new GitHubWebhookPullRequestReviewCommentLinksBuilder();
    }

    public static GitHubWebhookPullRequestReviewCommentLinksBuilder builder(final GitHubWebhookPullRequestReviewCommentLinks from) {
        return new GitHubWebhookPullRequestReviewCommentLinksBuilder()
                .html(from.html())
                .pullRequest(from.pullRequest())
                .self(from.self());
    }

    public GitHubWebhookPullRequestReviewCommentLinksBuilder html(final GitHubWebhookLink html) {
        this.html = html;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentLinksBuilder pullRequest(final GitHubWebhookLink pullRequest) {
        this.pullRequest = pullRequest;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentLinksBuilder self(final GitHubWebhookLink self) {
        this.self = self;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentLinks build() {
        return new GitHubWebhookPullRequestReviewCommentLinks(html, pullRequest, self);
    }
}
