package io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookWebhookAttributionPullRequestReviewPullRequestReviewUrlBuilder {

    private String pullRequestReviewUrl;
    private String htmlUrl;

    private GitHubWebhookWebhookAttributionPullRequestReviewPullRequestReviewUrlBuilder() {}

    public static GitHubWebhookWebhookAttributionPullRequestReviewPullRequestReviewUrlBuilder builder() {
        return new GitHubWebhookWebhookAttributionPullRequestReviewPullRequestReviewUrlBuilder();
    }

    public static GitHubWebhookWebhookAttributionPullRequestReviewPullRequestReviewUrlBuilder builder(final GitHubWebhookWebhookAttributionPullRequestReviewPullRequestReviewUrl from) {
        return new GitHubWebhookWebhookAttributionPullRequestReviewPullRequestReviewUrlBuilder()
                .pullRequestReviewUrl(from.pullRequestReviewUrl())
                .htmlUrl(from.htmlUrl());
    }

    public GitHubWebhookWebhookAttributionPullRequestReviewPullRequestReviewUrlBuilder pullRequestReviewUrl(final String pullRequestReviewUrl) {
        this.pullRequestReviewUrl = pullRequestReviewUrl;
        return this;
    }

    public GitHubWebhookWebhookAttributionPullRequestReviewPullRequestReviewUrlBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookWebhookAttributionPullRequestReviewPullRequestReviewUrl build() {
        return new GitHubWebhookWebhookAttributionPullRequestReviewPullRequestReviewUrl(pullRequestReviewUrl, htmlUrl);
    }
}
