package io.github.piotr_janczukowicz.github.webhook.deploymentreview;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUserWithoutViewType;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookDeploymentReviewApprovedReviewer(
        @Nullable GitHubWebhookUserWithoutViewType reviewer,
        @Nullable GitHubWebhookDeploymentReviewApprovedReviewerType type) {}
