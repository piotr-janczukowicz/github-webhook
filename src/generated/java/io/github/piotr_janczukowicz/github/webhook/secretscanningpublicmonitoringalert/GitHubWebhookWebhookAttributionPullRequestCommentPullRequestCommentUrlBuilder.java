package io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookWebhookAttributionPullRequestCommentPullRequestCommentUrlBuilder {

    private String pullRequestCommentUrl;
    private String htmlUrl;

    private GitHubWebhookWebhookAttributionPullRequestCommentPullRequestCommentUrlBuilder() {}

    public static GitHubWebhookWebhookAttributionPullRequestCommentPullRequestCommentUrlBuilder builder() {
        return new GitHubWebhookWebhookAttributionPullRequestCommentPullRequestCommentUrlBuilder();
    }

    public static GitHubWebhookWebhookAttributionPullRequestCommentPullRequestCommentUrlBuilder builder(final GitHubWebhookWebhookAttributionPullRequestCommentPullRequestCommentUrl from) {
        return new GitHubWebhookWebhookAttributionPullRequestCommentPullRequestCommentUrlBuilder()
                .pullRequestCommentUrl(from.pullRequestCommentUrl())
                .htmlUrl(from.htmlUrl());
    }

    public GitHubWebhookWebhookAttributionPullRequestCommentPullRequestCommentUrlBuilder pullRequestCommentUrl(final String pullRequestCommentUrl) {
        this.pullRequestCommentUrl = pullRequestCommentUrl;
        return this;
    }

    public GitHubWebhookWebhookAttributionPullRequestCommentPullRequestCommentUrlBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookWebhookAttributionPullRequestCommentPullRequestCommentUrl build() {
        return new GitHubWebhookWebhookAttributionPullRequestCommentPullRequestCommentUrl(pullRequestCommentUrl, htmlUrl);
    }
}
