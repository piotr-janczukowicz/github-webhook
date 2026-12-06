package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookCopilotCodeReviewParametersBuilder {

    private Boolean reviewDraftPullRequests;
    private Boolean reviewOnPush;

    private GitHubWebhookCopilotCodeReviewParametersBuilder() {}

    public static GitHubWebhookCopilotCodeReviewParametersBuilder builder() {
        return new GitHubWebhookCopilotCodeReviewParametersBuilder();
    }

    public static GitHubWebhookCopilotCodeReviewParametersBuilder builder(final GitHubWebhookCopilotCodeReviewParameters from) {
        return new GitHubWebhookCopilotCodeReviewParametersBuilder()
                .reviewDraftPullRequests(from.reviewDraftPullRequests())
                .reviewOnPush(from.reviewOnPush());
    }

    public GitHubWebhookCopilotCodeReviewParametersBuilder reviewDraftPullRequests(final Boolean reviewDraftPullRequests) {
        this.reviewDraftPullRequests = reviewDraftPullRequests;
        return this;
    }

    public GitHubWebhookCopilotCodeReviewParametersBuilder reviewOnPush(final Boolean reviewOnPush) {
        this.reviewOnPush = reviewOnPush;
        return this;
    }

    public GitHubWebhookCopilotCodeReviewParameters build() {
        return new GitHubWebhookCopilotCodeReviewParameters(reviewDraftPullRequests, reviewOnPush);
    }
}
