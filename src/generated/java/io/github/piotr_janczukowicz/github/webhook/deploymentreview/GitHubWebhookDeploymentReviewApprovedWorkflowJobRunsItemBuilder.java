package io.github.piotr_janczukowicz.github.webhook.deploymentreview;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubWebhookDeploymentReviewApprovedWorkflowJobRunsItemBuilder {

    private Instant createdAt;
    private String environment;
    private String htmlUrl;
    private Long id;
    private String name;
    private String status;
    private Instant updatedAt;

    private GitHubWebhookDeploymentReviewApprovedWorkflowJobRunsItemBuilder() {}

    public static GitHubWebhookDeploymentReviewApprovedWorkflowJobRunsItemBuilder builder() {
        return new GitHubWebhookDeploymentReviewApprovedWorkflowJobRunsItemBuilder();
    }

    public static GitHubWebhookDeploymentReviewApprovedWorkflowJobRunsItemBuilder builder(final GitHubWebhookDeploymentReviewApprovedWorkflowJobRunsItem from) {
        return new GitHubWebhookDeploymentReviewApprovedWorkflowJobRunsItemBuilder()
                .createdAt(from.createdAt())
                .environment(from.environment())
                .htmlUrl(from.htmlUrl())
                .id(from.id())
                .name(from.name())
                .status(from.status())
                .updatedAt(from.updatedAt());
    }

    public GitHubWebhookDeploymentReviewApprovedWorkflowJobRunsItemBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookDeploymentReviewApprovedWorkflowJobRunsItemBuilder environment(final String environment) {
        this.environment = environment;
        return this;
    }

    public GitHubWebhookDeploymentReviewApprovedWorkflowJobRunsItemBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookDeploymentReviewApprovedWorkflowJobRunsItemBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookDeploymentReviewApprovedWorkflowJobRunsItemBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookDeploymentReviewApprovedWorkflowJobRunsItemBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitHubWebhookDeploymentReviewApprovedWorkflowJobRunsItemBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookDeploymentReviewApprovedWorkflowJobRunsItem build() {
        return new GitHubWebhookDeploymentReviewApprovedWorkflowJobRunsItem(createdAt, environment, htmlUrl, id, name, status, updatedAt);
    }
}
