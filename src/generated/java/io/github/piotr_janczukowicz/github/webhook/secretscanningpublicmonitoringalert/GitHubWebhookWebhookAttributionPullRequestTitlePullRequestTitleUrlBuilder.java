package io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookWebhookAttributionPullRequestTitlePullRequestTitleUrlBuilder {

    private String pullRequestTitleUrl;
    private String htmlUrl;

    private GitHubWebhookWebhookAttributionPullRequestTitlePullRequestTitleUrlBuilder() {}

    public static GitHubWebhookWebhookAttributionPullRequestTitlePullRequestTitleUrlBuilder builder() {
        return new GitHubWebhookWebhookAttributionPullRequestTitlePullRequestTitleUrlBuilder();
    }

    public static GitHubWebhookWebhookAttributionPullRequestTitlePullRequestTitleUrlBuilder builder(final GitHubWebhookWebhookAttributionPullRequestTitlePullRequestTitleUrl from) {
        return new GitHubWebhookWebhookAttributionPullRequestTitlePullRequestTitleUrlBuilder()
                .pullRequestTitleUrl(from.pullRequestTitleUrl())
                .htmlUrl(from.htmlUrl());
    }

    public GitHubWebhookWebhookAttributionPullRequestTitlePullRequestTitleUrlBuilder pullRequestTitleUrl(final String pullRequestTitleUrl) {
        this.pullRequestTitleUrl = pullRequestTitleUrl;
        return this;
    }

    public GitHubWebhookWebhookAttributionPullRequestTitlePullRequestTitleUrlBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookWebhookAttributionPullRequestTitlePullRequestTitleUrl build() {
        return new GitHubWebhookWebhookAttributionPullRequestTitlePullRequestTitleUrl(pullRequestTitleUrl, htmlUrl);
    }
}
