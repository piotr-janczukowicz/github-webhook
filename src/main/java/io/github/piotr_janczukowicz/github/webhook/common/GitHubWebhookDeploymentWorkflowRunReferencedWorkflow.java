package io.github.piotr_janczukowicz.github.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookDeploymentWorkflowRunReferencedWorkflow(
        String path, @Nullable String ref, String sha) {
    public GitHubWebhookDeploymentWorkflowRunReferencedWorkflow {
        requireNonNull(path, "path");
        requireNonNull(sha, "sha");
    }
}
