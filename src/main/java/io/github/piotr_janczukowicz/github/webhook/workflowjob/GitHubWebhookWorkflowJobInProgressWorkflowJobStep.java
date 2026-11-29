package io.github.piotr_janczukowicz.github.webhook.workflowjob;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookWorkflowJobInProgressWorkflowJobStep(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant completedAt,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookWorkflowJobInProgressWorkflowJobStepConclusion conclusion,

        String name,
        int number,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant startedAt,

        GitHubWebhookWorkflowJobInProgressWorkflowJobStepStatus status) {
    public GitHubWebhookWorkflowJobInProgressWorkflowJobStep {
        requireNonNull(name, "name");
        requireNonNull(status, "status");
    }
}
