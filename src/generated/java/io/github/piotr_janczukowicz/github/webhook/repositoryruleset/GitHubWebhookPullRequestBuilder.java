package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookPullRequestBuilder {

    private GitHubWebhookPullRequestType type;
    private GitHubWebhookPullRequestParameters parameters;

    private GitHubWebhookPullRequestBuilder() {}

    public static GitHubWebhookPullRequestBuilder builder() {
        return new GitHubWebhookPullRequestBuilder();
    }

    public static GitHubWebhookPullRequestBuilder builder(final GitHubWebhookPullRequest from) {
        return new GitHubWebhookPullRequestBuilder()
                .type(from.type())
                .parameters(from.parameters());
    }

    public GitHubWebhookPullRequestBuilder type(final GitHubWebhookPullRequestType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookPullRequestBuilder parameters(final GitHubWebhookPullRequestParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubWebhookPullRequest build() {
        return new GitHubWebhookPullRequest(type, parameters);
    }
}
