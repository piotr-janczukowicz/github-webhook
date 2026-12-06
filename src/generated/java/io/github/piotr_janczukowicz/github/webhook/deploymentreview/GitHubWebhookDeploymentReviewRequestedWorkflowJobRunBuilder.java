package io.github.piotr_janczukowicz.github.webhook.deploymentreview;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubWebhookDeploymentReviewRequestedWorkflowJobRunBuilder {

    private Instant createdAt;
    private String environment;
    private String htmlUrl;
    private long id;
    private String name;
    private String status;
    private Instant updatedAt;

    private GitHubWebhookDeploymentReviewRequestedWorkflowJobRunBuilder() {}

    public static GitHubWebhookDeploymentReviewRequestedWorkflowJobRunBuilder builder() {
        return new GitHubWebhookDeploymentReviewRequestedWorkflowJobRunBuilder();
    }

    public static GitHubWebhookDeploymentReviewRequestedWorkflowJobRunBuilder builder(final GitHubWebhookDeploymentReviewRequestedWorkflowJobRun from) {
        return new GitHubWebhookDeploymentReviewRequestedWorkflowJobRunBuilder()
                .createdAt(from.createdAt())
                .environment(from.environment())
                .htmlUrl(from.htmlUrl())
                .id(from.id())
                .name(from.name())
                .status(from.status())
                .updatedAt(from.updatedAt());
    }

    public GitHubWebhookDeploymentReviewRequestedWorkflowJobRunBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookDeploymentReviewRequestedWorkflowJobRunBuilder environment(final String environment) {
        this.environment = environment;
        return this;
    }

    public GitHubWebhookDeploymentReviewRequestedWorkflowJobRunBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookDeploymentReviewRequestedWorkflowJobRunBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookDeploymentReviewRequestedWorkflowJobRunBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookDeploymentReviewRequestedWorkflowJobRunBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitHubWebhookDeploymentReviewRequestedWorkflowJobRunBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookDeploymentReviewRequestedWorkflowJobRun build() {
        return new GitHubWebhookDeploymentReviewRequestedWorkflowJobRun(createdAt, environment, htmlUrl, id, name, status, updatedAt);
    }
}
