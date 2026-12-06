package io.github.piotr_janczukowicz.github.webhook.deploymentreview;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookDeploymentReviewRequestedReviewerBuilder {

    private GitHubWebhookDeploymentReviewRequestedReviewerValue reviewer;
    private GitHubWebhookDeploymentReviewRequestedReviewerType type;

    private GitHubWebhookDeploymentReviewRequestedReviewerBuilder() {}

    public static GitHubWebhookDeploymentReviewRequestedReviewerBuilder builder() {
        return new GitHubWebhookDeploymentReviewRequestedReviewerBuilder();
    }

    public static GitHubWebhookDeploymentReviewRequestedReviewerBuilder builder(final GitHubWebhookDeploymentReviewRequestedReviewer from) {
        return new GitHubWebhookDeploymentReviewRequestedReviewerBuilder()
                .reviewer(from.reviewer())
                .type(from.type());
    }

    public GitHubWebhookDeploymentReviewRequestedReviewerBuilder reviewer(final GitHubWebhookDeploymentReviewRequestedReviewerValue reviewer) {
        this.reviewer = reviewer;
        return this;
    }

    public GitHubWebhookDeploymentReviewRequestedReviewerBuilder type(final GitHubWebhookDeploymentReviewRequestedReviewerType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookDeploymentReviewRequestedReviewer build() {
        return new GitHubWebhookDeploymentReviewRequestedReviewer(reviewer, type);
    }
}
