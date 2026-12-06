package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookRequiredLinearHistoryBuilder {

    private GitHubWebhookRequiredLinearHistoryType type;

    private GitHubWebhookRequiredLinearHistoryBuilder() {}

    public static GitHubWebhookRequiredLinearHistoryBuilder builder() {
        return new GitHubWebhookRequiredLinearHistoryBuilder();
    }

    public static GitHubWebhookRequiredLinearHistoryBuilder builder(final GitHubWebhookRequiredLinearHistory from) {
        return new GitHubWebhookRequiredLinearHistoryBuilder()
                .type(from.type());
    }

    public GitHubWebhookRequiredLinearHistoryBuilder type(final GitHubWebhookRequiredLinearHistoryType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookRequiredLinearHistory build() {
        return new GitHubWebhookRequiredLinearHistory(type);
    }
}
