package io.github.piotr_janczukowicz.github.webhook.deploymentreview;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUserWithoutViewType;

@Generated
public final class GitHubWebhookDeploymentReviewApprovedReviewerBuilder {

    private GitHubWebhookUserWithoutViewType reviewer;
    private GitHubWebhookDeploymentReviewApprovedReviewerType type;

    private GitHubWebhookDeploymentReviewApprovedReviewerBuilder() {}

    public static GitHubWebhookDeploymentReviewApprovedReviewerBuilder builder() {
        return new GitHubWebhookDeploymentReviewApprovedReviewerBuilder();
    }

    public static GitHubWebhookDeploymentReviewApprovedReviewerBuilder builder(final GitHubWebhookDeploymentReviewApprovedReviewer from) {
        return new GitHubWebhookDeploymentReviewApprovedReviewerBuilder()
                .reviewer(from.reviewer())
                .type(from.type());
    }

    public GitHubWebhookDeploymentReviewApprovedReviewerBuilder reviewer(final GitHubWebhookUserWithoutViewType reviewer) {
        this.reviewer = reviewer;
        return this;
    }

    public GitHubWebhookDeploymentReviewApprovedReviewerBuilder type(final GitHubWebhookDeploymentReviewApprovedReviewerType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookDeploymentReviewApprovedReviewer build() {
        return new GitHubWebhookDeploymentReviewApprovedReviewer(reviewer, type);
    }
}
