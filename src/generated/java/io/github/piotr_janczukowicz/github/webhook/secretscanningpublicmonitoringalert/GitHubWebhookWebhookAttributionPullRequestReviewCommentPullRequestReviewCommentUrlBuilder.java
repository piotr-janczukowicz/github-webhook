package io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookWebhookAttributionPullRequestReviewCommentPullRequestReviewCommentUrlBuilder {

    private String pullRequestReviewCommentUrl;
    private String htmlUrl;

    private GitHubWebhookWebhookAttributionPullRequestReviewCommentPullRequestReviewCommentUrlBuilder() {}

    public static GitHubWebhookWebhookAttributionPullRequestReviewCommentPullRequestReviewCommentUrlBuilder builder() {
        return new GitHubWebhookWebhookAttributionPullRequestReviewCommentPullRequestReviewCommentUrlBuilder();
    }

    public static GitHubWebhookWebhookAttributionPullRequestReviewCommentPullRequestReviewCommentUrlBuilder builder(final GitHubWebhookWebhookAttributionPullRequestReviewCommentPullRequestReviewCommentUrl from) {
        return new GitHubWebhookWebhookAttributionPullRequestReviewCommentPullRequestReviewCommentUrlBuilder()
                .pullRequestReviewCommentUrl(from.pullRequestReviewCommentUrl())
                .htmlUrl(from.htmlUrl());
    }

    public GitHubWebhookWebhookAttributionPullRequestReviewCommentPullRequestReviewCommentUrlBuilder pullRequestReviewCommentUrl(final String pullRequestReviewCommentUrl) {
        this.pullRequestReviewCommentUrl = pullRequestReviewCommentUrl;
        return this;
    }

    public GitHubWebhookWebhookAttributionPullRequestReviewCommentPullRequestReviewCommentUrlBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookWebhookAttributionPullRequestReviewCommentPullRequestReviewCommentUrl build() {
        return new GitHubWebhookWebhookAttributionPullRequestReviewCommentPullRequestReviewCommentUrl(pullRequestReviewCommentUrl, htmlUrl);
    }
}
