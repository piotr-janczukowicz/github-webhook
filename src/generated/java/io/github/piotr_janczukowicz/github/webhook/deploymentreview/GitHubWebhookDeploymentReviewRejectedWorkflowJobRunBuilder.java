package io.github.piotr_janczukowicz.github.webhook.deploymentreview;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubWebhookDeploymentReviewRejectedWorkflowJobRunBuilder {

    private String conclusion;
    private Instant createdAt;
    private String environment;
    private String htmlUrl;
    private Long id;
    private String name;
    private String status;
    private Instant updatedAt;

    private GitHubWebhookDeploymentReviewRejectedWorkflowJobRunBuilder() {}

    public static GitHubWebhookDeploymentReviewRejectedWorkflowJobRunBuilder builder() {
        return new GitHubWebhookDeploymentReviewRejectedWorkflowJobRunBuilder();
    }

    public static GitHubWebhookDeploymentReviewRejectedWorkflowJobRunBuilder builder(final GitHubWebhookDeploymentReviewRejectedWorkflowJobRun from) {
        return new GitHubWebhookDeploymentReviewRejectedWorkflowJobRunBuilder()
                .conclusion(from.conclusion())
                .createdAt(from.createdAt())
                .environment(from.environment())
                .htmlUrl(from.htmlUrl())
                .id(from.id())
                .name(from.name())
                .status(from.status())
                .updatedAt(from.updatedAt());
    }

    public GitHubWebhookDeploymentReviewRejectedWorkflowJobRunBuilder conclusion(final String conclusion) {
        this.conclusion = conclusion;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedWorkflowJobRunBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedWorkflowJobRunBuilder environment(final String environment) {
        this.environment = environment;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedWorkflowJobRunBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedWorkflowJobRunBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedWorkflowJobRunBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedWorkflowJobRunBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedWorkflowJobRunBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedWorkflowJobRun build() {
        return new GitHubWebhookDeploymentReviewRejectedWorkflowJobRun(conclusion, createdAt, environment, htmlUrl, id, name, status, updatedAt);
    }
}
