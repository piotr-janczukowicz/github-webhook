package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubWebhookIssuePullRequestBuilder {

    private String diffUrl;
    private String htmlUrl;
    private Instant mergedAt;
    private String patchUrl;
    private String url;

    private GitHubWebhookIssuePullRequestBuilder() {}

    public static GitHubWebhookIssuePullRequestBuilder builder() {
        return new GitHubWebhookIssuePullRequestBuilder();
    }

    public static GitHubWebhookIssuePullRequestBuilder builder(final GitHubWebhookIssuePullRequest from) {
        return new GitHubWebhookIssuePullRequestBuilder()
                .diffUrl(from.diffUrl())
                .htmlUrl(from.htmlUrl())
                .mergedAt(from.mergedAt())
                .patchUrl(from.patchUrl())
                .url(from.url());
    }

    public GitHubWebhookIssuePullRequestBuilder diffUrl(final String diffUrl) {
        this.diffUrl = diffUrl;
        return this;
    }

    public GitHubWebhookIssuePullRequestBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookIssuePullRequestBuilder mergedAt(final Instant mergedAt) {
        this.mergedAt = mergedAt;
        return this;
    }

    public GitHubWebhookIssuePullRequestBuilder patchUrl(final String patchUrl) {
        this.patchUrl = patchUrl;
        return this;
    }

    public GitHubWebhookIssuePullRequestBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookIssuePullRequest build() {
        return new GitHubWebhookIssuePullRequest(diffUrl, htmlUrl, mergedAt, patchUrl, url);
    }
}
