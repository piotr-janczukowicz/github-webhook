package io.github.piotr_janczukowicz.github.webhook.checkrun;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookCheckRunRequestedActionValueBuilder {

    private String identifier;

    private GitHubWebhookCheckRunRequestedActionValueBuilder() {}

    public static GitHubWebhookCheckRunRequestedActionValueBuilder builder() {
        return new GitHubWebhookCheckRunRequestedActionValueBuilder();
    }

    public static GitHubWebhookCheckRunRequestedActionValueBuilder builder(final GitHubWebhookCheckRunRequestedActionValue from) {
        return new GitHubWebhookCheckRunRequestedActionValueBuilder()
                .identifier(from.identifier());
    }

    public GitHubWebhookCheckRunRequestedActionValueBuilder identifier(final String identifier) {
        this.identifier = identifier;
        return this;
    }

    public GitHubWebhookCheckRunRequestedActionValue build() {
        return new GitHubWebhookCheckRunRequestedActionValue(identifier);
    }
}
