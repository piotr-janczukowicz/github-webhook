package io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookWebhookAttributionPullRequestBodyPullRequestBodyUrlBuilder {

    private String pullRequestBodyUrl;
    private String htmlUrl;

    private GitHubWebhookWebhookAttributionPullRequestBodyPullRequestBodyUrlBuilder() {}

    public static GitHubWebhookWebhookAttributionPullRequestBodyPullRequestBodyUrlBuilder builder() {
        return new GitHubWebhookWebhookAttributionPullRequestBodyPullRequestBodyUrlBuilder();
    }

    public static GitHubWebhookWebhookAttributionPullRequestBodyPullRequestBodyUrlBuilder builder(final GitHubWebhookWebhookAttributionPullRequestBodyPullRequestBodyUrl from) {
        return new GitHubWebhookWebhookAttributionPullRequestBodyPullRequestBodyUrlBuilder()
                .pullRequestBodyUrl(from.pullRequestBodyUrl())
                .htmlUrl(from.htmlUrl());
    }

    public GitHubWebhookWebhookAttributionPullRequestBodyPullRequestBodyUrlBuilder pullRequestBodyUrl(final String pullRequestBodyUrl) {
        this.pullRequestBodyUrl = pullRequestBodyUrl;
        return this;
    }

    public GitHubWebhookWebhookAttributionPullRequestBodyPullRequestBodyUrlBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookWebhookAttributionPullRequestBodyPullRequestBodyUrl build() {
        return new GitHubWebhookWebhookAttributionPullRequestBodyPullRequestBodyUrl(pullRequestBodyUrl, htmlUrl);
    }
}
