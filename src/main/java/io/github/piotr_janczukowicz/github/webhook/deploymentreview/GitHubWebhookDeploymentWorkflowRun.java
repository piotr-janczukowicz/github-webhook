package io.github.piotr_janczukowicz.github.webhook.deploymentreview;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCheckRunPullRequest;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDeploymentWorkflowRunConclusion;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDeploymentWorkflowRunReferencedWorkflow;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDeploymentWorkflowRunStatus;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookDeploymentWorkflowRun(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookUser actor,
        @Nullable String artifactsUrl,
        @Nullable String cancelUrl,
        long checkSuiteId,
        String checkSuiteNodeId,
        @Nullable String checkSuiteUrl,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookDeploymentWorkflowRunConclusion conclusion,
        Instant createdAt,
        String displayTitle,
        String event,
        String headBranch,

        @Nullable Map<String, Object> headCommit,

        @Nullable GitHubWebhookDeploymentWorkflowRunHeadRepository headRepository,
        String headSha,
        String htmlUrl,
        long id,
        @Nullable String jobsUrl,
        @Nullable String logsUrl,
        String name,
        String nodeId,
        String path,
        @Nullable String previousAttemptUrl,
        List<GitHubWebhookCheckRunPullRequest> pullRequests,
        @Nullable List<GitHubWebhookDeploymentWorkflowRunReferencedWorkflow> referencedWorkflows,
        @Nullable GitHubWebhookDeploymentWorkflowRunHeadRepository repository,
        @Nullable String rerunUrl,
        int runAttempt,
        int runNumber,
        Instant runStartedAt,
        GitHubWebhookDeploymentWorkflowRunStatus status,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookUser triggeringActor,
        Instant updatedAt,
        String url,
        long workflowId,
        @Nullable String workflowUrl) {
    public GitHubWebhookDeploymentWorkflowRun {
        requireNonNull(checkSuiteNodeId, "checkSuiteNodeId");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(displayTitle, "displayTitle");
        requireNonNull(event, "event");
        requireNonNull(headBranch, "headBranch");
        requireNonNull(headSha, "headSha");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(name, "name");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(path, "path");
        requireNonNull(pullRequests, "pullRequests");
        requireNonNull(runStartedAt, "runStartedAt");
        requireNonNull(status, "status");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(url, "url");
    }
}
