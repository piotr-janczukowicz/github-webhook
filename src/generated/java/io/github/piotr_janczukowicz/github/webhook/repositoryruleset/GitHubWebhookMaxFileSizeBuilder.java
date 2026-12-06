package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookMaxFileSizeBuilder {

    private GitHubWebhookMaxFileSizeType type;
    private GitHubWebhookMaxFileSizeParameters parameters;

    private GitHubWebhookMaxFileSizeBuilder() {}

    public static GitHubWebhookMaxFileSizeBuilder builder() {
        return new GitHubWebhookMaxFileSizeBuilder();
    }

    public static GitHubWebhookMaxFileSizeBuilder builder(final GitHubWebhookMaxFileSize from) {
        return new GitHubWebhookMaxFileSizeBuilder()
                .type(from.type())
                .parameters(from.parameters());
    }

    public GitHubWebhookMaxFileSizeBuilder type(final GitHubWebhookMaxFileSizeType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookMaxFileSizeBuilder parameters(final GitHubWebhookMaxFileSizeParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubWebhookMaxFileSize build() {
        return new GitHubWebhookMaxFileSize(type, parameters);
    }
}
