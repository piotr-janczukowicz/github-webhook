package io.github.piotr_janczukowicz.github.webhook.deploymentreview;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCheckRunPullRequest;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDeploymentWorkflowRunConclusion;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDeploymentWorkflowRunReferencedWorkflow;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDeploymentWorkflowRunStatus;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class GitHubWebhookDeploymentWorkflowRunBuilder {

    private GitHubWebhookUser actor;
    private String artifactsUrl;
    private String cancelUrl;
    private long checkSuiteId;
    private String checkSuiteNodeId;
    private String checkSuiteUrl;
    private GitHubWebhookDeploymentWorkflowRunConclusion conclusion;
    private Instant createdAt;
    private String displayTitle;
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
    private GitHubWebhookDeploymentWorkflowRunStatus status;
    private GitHubWebhookUser triggeringActor;
    private Instant updatedAt;
    private String url;
    private long workflowId;
    private String workflowUrl;

    private GitHubWebhookDeploymentWorkflowRunBuilder() {}

    public static GitHubWebhookDeploymentWorkflowRunBuilder builder() {
        return new GitHubWebhookDeploymentWorkflowRunBuilder();
    }

    public static GitHubWebhookDeploymentWorkflowRunBuilder builder(final GitHubWebhookDeploymentWorkflowRun from) {
        return new GitHubWebhookDeploymentWorkflowRunBuilder()
                .actor(from.actor())
                .artifactsUrl(from.artifactsUrl())
                .cancelUrl(from.cancelUrl())
                .checkSuiteId(from.checkSuiteId())
                .checkSuiteNodeId(from.checkSuiteNodeId())
                .checkSuiteUrl(from.checkSuiteUrl())
                .conclusion(from.conclusion())
                .createdAt(from.createdAt())
                .displayTitle(from.displayTitle())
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
                .workflowUrl(from.workflowUrl());
    }

    public GitHubWebhookDeploymentWorkflowRunBuilder actor(final GitHubWebhookUser actor) {
        this.actor = actor;
        return this;
    }

    public GitHubWebhookDeploymentWorkflowRunBuilder artifactsUrl(final String artifactsUrl) {
        this.artifactsUrl = artifactsUrl;
        return this;
    }

    public GitHubWebhookDeploymentWorkflowRunBuilder cancelUrl(final String cancelUrl) {
        this.cancelUrl = cancelUrl;
        return this;
    }

    public GitHubWebhookDeploymentWorkflowRunBuilder checkSuiteId(final long checkSuiteId) {
        this.checkSuiteId = checkSuiteId;
        return this;
    }

    public GitHubWebhookDeploymentWorkflowRunBuilder checkSuiteNodeId(final String checkSuiteNodeId) {
        this.checkSuiteNodeId = checkSuiteNodeId;
        return this;
    }

    public GitHubWebhookDeploymentWorkflowRunBuilder checkSuiteUrl(final String checkSuiteUrl) {
        this.checkSuiteUrl = checkSuiteUrl;
        return this;
    }

    public GitHubWebhookDeploymentWorkflowRunBuilder conclusion(final GitHubWebhookDeploymentWorkflowRunConclusion conclusion) {
        this.conclusion = conclusion;
        return this;
    }

    public GitHubWebhookDeploymentWorkflowRunBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookDeploymentWorkflowRunBuilder displayTitle(final String displayTitle) {
        this.displayTitle = displayTitle;
        return this;
    }

    public GitHubWebhookDeploymentWorkflowRunBuilder event(final String event) {
        this.event = event;
        return this;
    }

    public GitHubWebhookDeploymentWorkflowRunBuilder headBranch(final String headBranch) {
        this.headBranch = headBranch;
        return this;
    }

    public GitHubWebhookDeploymentWorkflowRunBuilder headCommit(final Map<String, Object> headCommit) {
        this.headCommit = headCommit;
        return this;
    }

    public GitHubWebhookDeploymentWorkflowRunBuilder headRepository(final GitHubWebhookDeploymentWorkflowRunHeadRepository headRepository) {
        this.headRepository = headRepository;
        return this;
    }

    public GitHubWebhookDeploymentWorkflowRunBuilder headSha(final String headSha) {
        this.headSha = headSha;
        return this;
    }

    public GitHubWebhookDeploymentWorkflowRunBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookDeploymentWorkflowRunBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookDeploymentWorkflowRunBuilder jobsUrl(final String jobsUrl) {
        this.jobsUrl = jobsUrl;
        return this;
    }

    public GitHubWebhookDeploymentWorkflowRunBuilder logsUrl(final String logsUrl) {
        this.logsUrl = logsUrl;
        return this;
    }

    public GitHubWebhookDeploymentWorkflowRunBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookDeploymentWorkflowRunBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookDeploymentWorkflowRunBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubWebhookDeploymentWorkflowRunBuilder previousAttemptUrl(final String previousAttemptUrl) {
        this.previousAttemptUrl = previousAttemptUrl;
        return this;
    }

    public GitHubWebhookDeploymentWorkflowRunBuilder pullRequests(final List<GitHubWebhookCheckRunPullRequest> pullRequests) {
        this.pullRequests = pullRequests;
        return this;
    }

    public GitHubWebhookDeploymentWorkflowRunBuilder referencedWorkflows(final List<GitHubWebhookDeploymentWorkflowRunReferencedWorkflow> referencedWorkflows) {
        this.referencedWorkflows = referencedWorkflows;
        return this;
    }

    public GitHubWebhookDeploymentWorkflowRunBuilder repository(final GitHubWebhookDeploymentWorkflowRunHeadRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookDeploymentWorkflowRunBuilder rerunUrl(final String rerunUrl) {
        this.rerunUrl = rerunUrl;
        return this;
    }

    public GitHubWebhookDeploymentWorkflowRunBuilder runAttempt(final int runAttempt) {
        this.runAttempt = runAttempt;
        return this;
    }

    public GitHubWebhookDeploymentWorkflowRunBuilder runNumber(final int runNumber) {
        this.runNumber = runNumber;
        return this;
    }

    public GitHubWebhookDeploymentWorkflowRunBuilder runStartedAt(final Instant runStartedAt) {
        this.runStartedAt = runStartedAt;
        return this;
    }

    public GitHubWebhookDeploymentWorkflowRunBuilder status(final GitHubWebhookDeploymentWorkflowRunStatus status) {
        this.status = status;
        return this;
    }

    public GitHubWebhookDeploymentWorkflowRunBuilder triggeringActor(final GitHubWebhookUser triggeringActor) {
        this.triggeringActor = triggeringActor;
        return this;
    }

    public GitHubWebhookDeploymentWorkflowRunBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookDeploymentWorkflowRunBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookDeploymentWorkflowRunBuilder workflowId(final long workflowId) {
        this.workflowId = workflowId;
        return this;
    }

    public GitHubWebhookDeploymentWorkflowRunBuilder workflowUrl(final String workflowUrl) {
        this.workflowUrl = workflowUrl;
        return this;
    }

    public GitHubWebhookDeploymentWorkflowRun build() {
        return new GitHubWebhookDeploymentWorkflowRun(actor, artifactsUrl, cancelUrl, checkSuiteId, checkSuiteNodeId, checkSuiteUrl, conclusion, createdAt, displayTitle, event, headBranch, headCommit, headRepository, headSha, htmlUrl, id, jobsUrl, logsUrl, name, nodeId, path, previousAttemptUrl, pullRequests, referencedWorkflows, repository, rerunUrl, runAttempt, runNumber, runStartedAt, status, triggeringActor, updatedAt, url, workflowId, workflowUrl);
    }
}
