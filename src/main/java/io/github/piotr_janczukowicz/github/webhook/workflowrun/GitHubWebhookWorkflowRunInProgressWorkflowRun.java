package io.github.piotr_janczukowicz.github.webhook.workflowrun;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCheckSuiteCompletedCheckSuiteStatus;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDeploymentWorkflowRunReferencedWorkflow;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleCommit;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUserWithoutViewType;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookWorkflowRunInProgressWorkflowRun(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookUserWithoutViewType actor,
        String artifactsUrl,
        String cancelUrl,
        long checkSuiteId,
        String checkSuiteNodeId,
        String checkSuiteUrl,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookWorkflowRunInProgressWorkflowRunConclusion conclusion,

        Instant createdAt,
        String event,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String headBranch,
        GitHubWebhookSimpleCommit headCommit,
        GitHubWebhookWorkflowRunInProgressWorkflowRunHeadRepository headRepository,
        String headSha,
        String htmlUrl,
        long id,
        String jobsUrl,
        String logsUrl,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String name,
        String nodeId,
        String path,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String previousAttemptUrl,
        List<@Nullable GitHubWebhookWorkflowRunPullRequest> pullRequests,
        @Nullable List<GitHubWebhookDeploymentWorkflowRunReferencedWorkflow> referencedWorkflows,
        GitHubWebhookWorkflowRunInProgressWorkflowRunRepository repository,
        String rerunUrl,
        int runAttempt,
        int runNumber,
        Instant runStartedAt,
        GitHubWebhookCheckSuiteCompletedCheckSuiteStatus status,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookUserWithoutViewType triggeringActor,
        Instant updatedAt,
        String url,
        long workflowId,
        String workflowUrl) {
    public GitHubWebhookWorkflowRunInProgressWorkflowRun {
        requireNonNull(artifactsUrl, "artifactsUrl");
        requireNonNull(cancelUrl, "cancelUrl");
        requireNonNull(checkSuiteNodeId, "checkSuiteNodeId");
        requireNonNull(checkSuiteUrl, "checkSuiteUrl");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(event, "event");
        requireNonNull(headCommit, "headCommit");
        requireNonNull(headRepository, "headRepository");
        requireNonNull(headSha, "headSha");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(jobsUrl, "jobsUrl");
        requireNonNull(logsUrl, "logsUrl");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(path, "path");
        requireNonNull(pullRequests, "pullRequests");
        requireNonNull(repository, "repository");
        requireNonNull(rerunUrl, "rerunUrl");
        requireNonNull(runStartedAt, "runStartedAt");
        requireNonNull(status, "status");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(url, "url");
        requireNonNull(workflowUrl, "workflowUrl");
    }
}
