package io.github.piotr_janczukowicz.github.webhook.pagebuild;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookPageBuildValueErrorBuilder {

    private String message;

    private GitHubWebhookPageBuildValueErrorBuilder() {}

    public static GitHubWebhookPageBuildValueErrorBuilder builder() {
        return new GitHubWebhookPageBuildValueErrorBuilder();
    }

    public static GitHubWebhookPageBuildValueErrorBuilder builder(final GitHubWebhookPageBuildValueError from) {
        return new GitHubWebhookPageBuildValueErrorBuilder()
                .message(from.message());
    }

    public GitHubWebhookPageBuildValueErrorBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubWebhookPageBuildValueError build() {
        return new GitHubWebhookPageBuildValueError(message);
    }
}
