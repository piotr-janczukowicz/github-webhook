package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookRequiredSignaturesBuilder {

    private GitHubWebhookRequiredSignaturesType type;

    private GitHubWebhookRequiredSignaturesBuilder() {}

    public static GitHubWebhookRequiredSignaturesBuilder builder() {
        return new GitHubWebhookRequiredSignaturesBuilder();
    }

    public static GitHubWebhookRequiredSignaturesBuilder builder(final GitHubWebhookRequiredSignatures from) {
        return new GitHubWebhookRequiredSignaturesBuilder()
                .type(from.type());
    }

    public GitHubWebhookRequiredSignaturesBuilder type(final GitHubWebhookRequiredSignaturesType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookRequiredSignatures build() {
        return new GitHubWebhookRequiredSignatures(type);
    }
}
