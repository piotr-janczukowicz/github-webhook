package io.github.piotr_janczukowicz.github.webhook.deploymentreview;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCheckRunPullRequest;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDeploymentWorkflowRunConclusion;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDeploymentWorkflowRunReferencedWorkflow;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class GitHubWebhookDeploymentReviewRejectedWorkflowRunBuilder {

    private GitHubWebhookUser actor;
    private String artifactsUrl;
    private String cancelUrl;
    private long checkSuiteId;
    private String checkSuiteNodeId;
    private String checkSuiteUrl;
    private GitHubWebhookDeploymentWorkflowRunConclusion conclusion;
    private Instant createdAt;
    private String event;
    private String headBranch;
    private Map<String, Object> headCommit;
    private GitHubWebhookDeploymentWorkflowRunHeadRepository headRepository;
    private String headSha;
    private String htmlUrl;
    private long id;
    private String jobsUrl;
    private String logsUrl;
    private String name;
    private String nodeId;
    private String path;
    private String previousAttemptUrl;
    private List<GitHubWebhookCheckRunPullRequest> pullRequests;
    private List<GitHubWebhookDeploymentWorkflowRunReferencedWorkflow> referencedWorkflows;
    private GitHubWebhookDeploymentWorkflowRunHeadRepository repository;
    private String rerunUrl;
    private int runAttempt;
    private int runNumber;
    private Instant runStartedAt;
    private GitHubWebhookDeploymentReviewRejectedWorkflowRunStatus status;
    private GitHubWebhookUser triggeringActor;
    private Instant updatedAt;
    private String url;
    private long workflowId;
    private String workflowUrl;
    private String displayTitle;

    private GitHubWebhookDeploymentReviewRejectedWorkflowRunBuilder() {}

    public static GitHubWebhookDeploymentReviewRejectedWorkflowRunBuilder builder() {
        return new GitHubWebhookDeploymentReviewRejectedWorkflowRunBuilder();
    }

    public static GitHubWebhookDeploymentReviewRejectedWorkflowRunBuilder builder(final GitHubWebhookDeploymentReviewRejectedWorkflowRun from) {
        return new GitHubWebhookDeploymentReviewRejectedWorkflowRunBuilder()
                .actor(from.actor())
                .artifactsUrl(from.artifactsUrl())
                .cancelUrl(from.cancelUrl())
                .checkSuiteId(from.checkSuiteId())
                .checkSuiteNodeId(from.checkSuiteNodeId())
                .checkSuiteUrl(from.checkSuiteUrl())
                .conclusion(from.conclusion())
                .createdAt(from.createdAt())
                .event(from.event())
                .headBranch(from.headBranch())
                .headCommit(from.headCommit())
                .headRepository(from.headRepository())
                .headSha(from.headSha())
                .htmlUrl(from.htmlUrl())
                .id(from.id())
                .jobsUrl(from.jobsUrl())
                .logsUrl(from.logsUrl())
                .name(from.name())
                .nodeId(from.nodeId())
                .path(from.path())
                .previousAttemptUrl(from.previousAttemptUrl())
                .pullRequests(from.pullRequests())
                .referencedWorkflows(from.referencedWorkflows())
                .repository(from.repository())
                .rerunUrl(from.rerunUrl())
                .runAttempt(from.runAttempt())
                .runNumber(from.runNumber())
                .runStartedAt(from.runStartedAt())
                .status(from.status())
                .triggeringActor(from.triggeringActor())
                .updatedAt(from.updatedAt())
                .url(from.url())
                .workflowId(from.workflowId())
                .workflowUrl(from.workflowUrl())
                .displayTitle(from.displayTitle());
    }

    public GitHubWebhookDeploymentReviewRejectedWorkflowRunBuilder actor(final GitHubWebhookUser actor) {
        this.actor = actor;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedWorkflowRunBuilder artifactsUrl(final String artifactsUrl) {
        this.artifactsUrl = artifactsUrl;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedWorkflowRunBuilder cancelUrl(final String cancelUrl) {
        this.cancelUrl = cancelUrl;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedWorkflowRunBuilder checkSuiteId(final long checkSuiteId) {
        this.checkSuiteId = checkSuiteId;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedWorkflowRunBuilder checkSuiteNodeId(final String checkSuiteNodeId) {
        this.checkSuiteNodeId = checkSuiteNodeId;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedWorkflowRunBuilder checkSuiteUrl(final String checkSuiteUrl) {
        this.checkSuiteUrl = checkSuiteUrl;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedWorkflowRunBuilder conclusion(final GitHubWebhookDeploymentWorkflowRunConclusion conclusion) {
        this.conclusion = conclusion;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedWorkflowRunBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedWorkflowRunBuilder event(final String event) {
        this.event = event;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedWorkflowRunBuilder headBranch(final String headBranch) {
        this.headBranch = headBranch;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedWorkflowRunBuilder headCommit(final Map<String, Object> headCommit) {
        this.headCommit = headCommit;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedWorkflowRunBuilder headRepository(final GitHubWebhookDeploymentWorkflowRunHeadRepository headRepository) {
        this.headRepository = headRepository;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedWorkflowRunBuilder headSha(final String headSha) {
        this.headSha = headSha;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedWorkflowRunBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedWorkflowRunBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedWorkflowRunBuilder jobsUrl(final String jobsUrl) {
        this.jobsUrl = jobsUrl;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedWorkflowRunBuilder logsUrl(final String logsUrl) {
        this.logsUrl = logsUrl;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedWorkflowRunBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedWorkflowRunBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedWorkflowRunBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedWorkflowRunBuilder previousAttemptUrl(final String previousAttemptUrl) {
        this.previousAttemptUrl = previousAttemptUrl;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedWorkflowRunBuilder pullRequests(final List<GitHubWebhookCheckRunPullRequest> pullRequests) {
        this.pullRequests = pullRequests;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedWorkflowRunBuilder referencedWorkflows(final List<GitHubWebhookDeploymentWorkflowRunReferencedWorkflow> referencedWorkflows) {
        this.referencedWorkflows = referencedWorkflows;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedWorkflowRunBuilder repository(final GitHubWebhookDeploymentWorkflowRunHeadRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedWorkflowRunBuilder rerunUrl(final String rerunUrl) {
        this.rerunUrl = rerunUrl;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedWorkflowRunBuilder runAttempt(final int runAttempt) {
        this.runAttempt = runAttempt;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedWorkflowRunBuilder runNumber(final int runNumber) {
        this.runNumber = runNumber;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedWorkflowRunBuilder runStartedAt(final Instant runStartedAt) {
        this.runStartedAt = runStartedAt;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedWorkflowRunBuilder status(final GitHubWebhookDeploymentReviewRejectedWorkflowRunStatus status) {
        this.status = status;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedWorkflowRunBuilder triggeringActor(final GitHubWebhookUser triggeringActor) {
        this.triggeringActor = triggeringActor;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedWorkflowRunBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedWorkflowRunBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedWorkflowRunBuilder workflowId(final long workflowId) {
        this.workflowId = workflowId;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedWorkflowRunBuilder workflowUrl(final String workflowUrl) {
        this.workflowUrl = workflowUrl;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedWorkflowRunBuilder displayTitle(final String displayTitle) {
        this.displayTitle = displayTitle;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedWorkflowRun build() {
        return new GitHubWebhookDeploymentReviewRejectedWorkflowRun(actor, artifactsUrl, cancelUrl, checkSuiteId, checkSuiteNodeId, checkSuiteUrl, conclusion, createdAt, event, headBranch, headCommit, headRepository, headSha, htmlUrl, id, jobsUrl, logsUrl, name, nodeId, path, previousAttemptUrl, pullRequests, referencedWorkflows, repository, rerunUrl, runAttempt, runNumber, runStartedAt, status, triggeringActor, updatedAt, url, workflowId, workflowUrl, displayTitle);
    }
}
