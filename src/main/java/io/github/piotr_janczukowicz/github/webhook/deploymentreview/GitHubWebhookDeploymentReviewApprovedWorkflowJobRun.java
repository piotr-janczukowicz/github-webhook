package io.github.piotr_janczukowicz.github.webhook.deploymentreview;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookDeploymentReviewApprovedWorkflowJobRun(
        Instant createdAt, String environment, String htmlUrl, long id, String status, Instant updatedAt) {

    public GitHubWebhookDeploymentReviewApprovedWorkflowJobRun {
        requireNonNull(createdAt, "createdAt");
        requireNonNull(environment, "environment");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(status, "status");
        requireNonNull(updatedAt, "updatedAt");
    }
}
