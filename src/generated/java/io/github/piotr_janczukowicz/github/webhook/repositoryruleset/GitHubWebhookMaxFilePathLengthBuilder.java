package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookMaxFilePathLengthBuilder {

    private GitHubWebhookMaxFilePathLengthType type;
    private GitHubWebhookMaxFilePathLengthParameters parameters;

    private GitHubWebhookMaxFilePathLengthBuilder() {}

    public static GitHubWebhookMaxFilePathLengthBuilder builder() {
        return new GitHubWebhookMaxFilePathLengthBuilder();
    }

    public static GitHubWebhookMaxFilePathLengthBuilder builder(final GitHubWebhookMaxFilePathLength from) {
        return new GitHubWebhookMaxFilePathLengthBuilder()
                .type(from.type())
                .parameters(from.parameters());
    }

    public GitHubWebhookMaxFilePathLengthBuilder type(final GitHubWebhookMaxFilePathLengthType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookMaxFilePathLengthBuilder parameters(final GitHubWebhookMaxFilePathLengthParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubWebhookMaxFilePathLength build() {
        return new GitHubWebhookMaxFilePathLength(type, parameters);
    }
}
