package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookMaxFilePathLengthParametersBuilder {

    private int maxFilePathLength;

    private GitHubWebhookMaxFilePathLengthParametersBuilder() {}

    public static GitHubWebhookMaxFilePathLengthParametersBuilder builder() {
        return new GitHubWebhookMaxFilePathLengthParametersBuilder();
    }

    public static GitHubWebhookMaxFilePathLengthParametersBuilder builder(final GitHubWebhookMaxFilePathLengthParameters from) {
        return new GitHubWebhookMaxFilePathLengthParametersBuilder()
                .maxFilePathLength(from.maxFilePathLength());
    }

    public GitHubWebhookMaxFilePathLengthParametersBuilder maxFilePathLength(final int maxFilePathLength) {
        this.maxFilePathLength = maxFilePathLength;
        return this;
    }

    public GitHubWebhookMaxFilePathLengthParameters build() {
        return new GitHubWebhookMaxFilePathLengthParameters(maxFilePathLength);
    }
}
