package io.github.piotr_janczukowicz.github.webhook.workflowjob;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookWorkflowJobInProgressWorkflowJob(
        String checkRunUrl,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant completedAt,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookWorkflowJobInProgressWorkflowJobConclusion conclusion,

        Instant createdAt,

        String headSha,
        String htmlUrl,
        long id,
        List<String> labels,
        String name,
        String nodeId,
        int runAttempt,
        long runId,
        String runUrl,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Long runnerGroupId,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String runnerGroupName,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Long runnerId,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String runnerName,

        Instant startedAt,

        GitHubWebhookWorkflowJobInProgressWorkflowJobStatus status,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String headBranch,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String workflowName,
        List<GitHubWebhookWorkflowJobInProgressWorkflowJobStep> steps,
        String url) {
    public GitHubWebhookWorkflowJobInProgressWorkflowJob {
        requireNonNull(checkRunUrl, "checkRunUrl");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(headSha, "headSha");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(labels, "labels");
        requireNonNull(name, "name");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(runUrl, "runUrl");
        requireNonNull(startedAt, "startedAt");
        requireNonNull(status, "status");
        requireNonNull(steps, "steps");
        requireNonNull(url, "url");
    }
}
