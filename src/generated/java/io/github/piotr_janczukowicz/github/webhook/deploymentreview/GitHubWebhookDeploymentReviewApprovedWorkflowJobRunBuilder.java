package io.github.piotr_janczukowicz.github.webhook.deploymentreview;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubWebhookDeploymentReviewApprovedWorkflowJobRunBuilder {

    private Instant createdAt;
    private String environment;
    private String htmlUrl;
    private long id;
    private String status;
    private Instant updatedAt;

    private GitHubWebhookDeploymentReviewApprovedWorkflowJobRunBuilder() {}

    public static GitHubWebhookDeploymentReviewApprovedWorkflowJobRunBuilder builder() {
        return new GitHubWebhookDeploymentReviewApprovedWorkflowJobRunBuilder();
    }

    public static GitHubWebhookDeploymentReviewApprovedWorkflowJobRunBuilder builder(final GitHubWebhookDeploymentReviewApprovedWorkflowJobRun from) {
        return new GitHubWebhookDeploymentReviewApprovedWorkflowJobRunBuilder()
                .createdAt(from.createdAt())
                .environment(from.environment())
                .htmlUrl(from.htmlUrl())
                .id(from.id())
                .status(from.status())
                .updatedAt(from.updatedAt());
    }

    public GitHubWebhookDeploymentReviewApprovedWorkflowJobRunBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookDeploymentReviewApprovedWorkflowJobRunBuilder environment(final String environment) {
        this.environment = environment;
        return this;
    }

    public GitHubWebhookDeploymentReviewApprovedWorkflowJobRunBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookDeploymentReviewApprovedWorkflowJobRunBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookDeploymentReviewApprovedWorkflowJobRunBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitHubWebhookDeploymentReviewApprovedWorkflowJobRunBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookDeploymentReviewApprovedWorkflowJobRun build() {
        return new GitHubWebhookDeploymentReviewApprovedWorkflowJobRun(createdAt, environment, htmlUrl, id, status, updatedAt);
    }
}
