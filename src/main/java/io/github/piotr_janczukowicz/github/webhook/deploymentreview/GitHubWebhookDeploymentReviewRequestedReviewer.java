package io.github.piotr_janczukowicz.github.webhook.deploymentreview;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookDeploymentReviewRequestedReviewer(
        @Nullable GitHubWebhookDeploymentReviewRequestedReviewerValue reviewer,
        @Nullable GitHubWebhookDeploymentReviewRequestedReviewerType type) {}
