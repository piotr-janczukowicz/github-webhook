package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookCheckRunPullRequestBuilder {

    private long id;
    private int number;
    private String url;
    private GitHubWebhookCheckRunPullRequestBase head;
    private GitHubWebhookCheckRunPullRequestBase base;

    private GitHubWebhookCheckRunPullRequestBuilder() {}

    public static GitHubWebhookCheckRunPullRequestBuilder builder() {
        return new GitHubWebhookCheckRunPullRequestBuilder();
    }

    public static GitHubWebhookCheckRunPullRequestBuilder builder(final GitHubWebhookCheckRunPullRequest from) {
        return new GitHubWebhookCheckRunPullRequestBuilder()
                .id(from.id())
                .number(from.number())
                .url(from.url())
                .head(from.head())
                .base(from.base());
    }

    public GitHubWebhookCheckRunPullRequestBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookCheckRunPullRequestBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookCheckRunPullRequestBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookCheckRunPullRequestBuilder head(final GitHubWebhookCheckRunPullRequestBase head) {
        this.head = head;
        return this;
    }

    public GitHubWebhookCheckRunPullRequestBuilder base(final GitHubWebhookCheckRunPullRequestBase base) {
        this.base = base;
        return this;
    }

    public GitHubWebhookCheckRunPullRequest build() {
        return new GitHubWebhookCheckRunPullRequest(id, number, url, head, base);
    }
}
