package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookCopilotCodeReviewBuilder {

    private GitHubWebhookCopilotCodeReviewType type;
    private GitHubWebhookCopilotCodeReviewParameters parameters;

    private GitHubWebhookCopilotCodeReviewBuilder() {}

    public static GitHubWebhookCopilotCodeReviewBuilder builder() {
        return new GitHubWebhookCopilotCodeReviewBuilder();
    }

    public static GitHubWebhookCopilotCodeReviewBuilder builder(final GitHubWebhookCopilotCodeReview from) {
        return new GitHubWebhookCopilotCodeReviewBuilder()
                .type(from.type())
                .parameters(from.parameters());
    }

    public GitHubWebhookCopilotCodeReviewBuilder type(final GitHubWebhookCopilotCodeReviewType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookCopilotCodeReviewBuilder parameters(final GitHubWebhookCopilotCodeReviewParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubWebhookCopilotCodeReview build() {
        return new GitHubWebhookCopilotCodeReview(type, parameters);
    }
}
