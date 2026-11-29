package io.github.piotr_janczukowicz.github.webhook.deploymentreview;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookDeploymentReviewRejectedWorkflowJobRun(
        @Nullable String conclusion,

        @Nullable Instant createdAt,

        @Nullable String environment,
        @Nullable String htmlUrl,
        @Nullable Long id,
        @Nullable String name,
        @Nullable String status,

        @Nullable Instant updatedAt) {}
