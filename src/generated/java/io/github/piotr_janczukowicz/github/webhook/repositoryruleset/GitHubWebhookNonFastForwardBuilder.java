package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookNonFastForwardBuilder {

    private GitHubWebhookNonFastForwardType type;

    private GitHubWebhookNonFastForwardBuilder() {}

    public static GitHubWebhookNonFastForwardBuilder builder() {
        return new GitHubWebhookNonFastForwardBuilder();
    }

    public static GitHubWebhookNonFastForwardBuilder builder(final GitHubWebhookNonFastForward from) {
        return new GitHubWebhookNonFastForwardBuilder()
                .type(from.type());
    }

    public GitHubWebhookNonFastForwardBuilder type(final GitHubWebhookNonFastForwardType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookNonFastForward build() {
        return new GitHubWebhookNonFastForward(type);
    }
}
