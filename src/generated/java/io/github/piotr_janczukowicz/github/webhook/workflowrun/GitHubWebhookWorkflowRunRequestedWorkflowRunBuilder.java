package io.github.piotr_janczukowicz.github.webhook.workflowrun;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCheckSuiteCompletedCheckSuiteConclusion;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDeploymentWorkflowRunReferencedWorkflow;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleCommit;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubWebhookWorkflowRunRequestedWorkflowRunBuilder {

    private GitHubWebhookUser actor;
    private String artifactsUrl;
    private String cancelUrl;
    private long checkSuiteId;
    private String checkSuiteNodeId;
    private String checkSuiteUrl;
    private GitHubWebhookCheckSuiteCompletedCheckSuiteConclusion conclusion;
    private Instant createdAt;
    private String event;
    private String headBranch;
    private GitHubWebhookSimpleCommit headCommit;
    private GitHubWebhookRepositoryLite headRepository;
    private String headSha;
    private String htmlUrl;
    private long id;
    private String jobsUrl;
    private String logsUrl;
    private String name;
    private String nodeId;
    private String path;
    private String previousAttemptUrl;
    private List<GitHubWebhookWorkflowRunPullRequest> pullRequests;
    private List<GitHubWebhookDeploymentWorkflowRunReferencedWorkflow> referencedWorkflows;
    private GitHubWebhookRepositoryLite repository;
    private String rerunUrl;
    private int runAttempt;
    private int runNumber;
    private Instant runStartedAt;
    private GitHubWebhookWorkflowRunStatus status;
    private GitHubWebhookUser triggeringActor;
    private Instant updatedAt;
    private String url;
    private long workflowId;
    private String workflowUrl;
    private String displayTitle;

    private GitHubWebhookWorkflowRunRequestedWorkflowRunBuilder() {}

    public static GitHubWebhookWorkflowRunRequestedWorkflowRunBuilder builder() {
        return new GitHubWebhookWorkflowRunRequestedWorkflowRunBuilder();
    }

    public static GitHubWebhookWorkflowRunRequestedWorkflowRunBuilder builder(final GitHubWebhookWorkflowRunRequestedWorkflowRun from) {
        return new GitHubWebhookWorkflowRunRequestedWorkflowRunBuilder()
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

    public GitHubWebhookWorkflowRunRequestedWorkflowRunBuilder actor(final GitHubWebhookUser actor) {
        this.actor = actor;
        return this;
    }

    public GitHubWebhookWorkflowRunRequestedWorkflowRunBuilder artifactsUrl(final String artifactsUrl) {
        this.artifactsUrl = artifactsUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunRequestedWorkflowRunBuilder cancelUrl(final String cancelUrl) {
        this.cancelUrl = cancelUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunRequestedWorkflowRunBuilder checkSuiteId(final long checkSuiteId) {
        this.checkSuiteId = checkSuiteId;
        return this;
    }

    public GitHubWebhookWorkflowRunRequestedWorkflowRunBuilder checkSuiteNodeId(final String checkSuiteNodeId) {
        this.checkSuiteNodeId = checkSuiteNodeId;
        return this;
    }

    public GitHubWebhookWorkflowRunRequestedWorkflowRunBuilder checkSuiteUrl(final String checkSuiteUrl) {
        this.checkSuiteUrl = checkSuiteUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunRequestedWorkflowRunBuilder conclusion(final GitHubWebhookCheckSuiteCompletedCheckSuiteConclusion conclusion) {
        this.conclusion = conclusion;
        return this;
    }

    public GitHubWebhookWorkflowRunRequestedWorkflowRunBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookWorkflowRunRequestedWorkflowRunBuilder event(final String event) {
        this.event = event;
        return this;
    }

    public GitHubWebhookWorkflowRunRequestedWorkflowRunBuilder headBranch(final String headBranch) {
        this.headBranch = headBranch;
        return this;
    }

    public GitHubWebhookWorkflowRunRequestedWorkflowRunBuilder headCommit(final GitHubWebhookSimpleCommit headCommit) {
        this.headCommit = headCommit;
        return this;
    }

    public GitHubWebhookWorkflowRunRequestedWorkflowRunBuilder headRepository(final GitHubWebhookRepositoryLite headRepository) {
        this.headRepository = headRepository;
        return this;
    }

    public GitHubWebhookWorkflowRunRequestedWorkflowRunBuilder headSha(final String headSha) {
        this.headSha = headSha;
        return this;
    }

    public GitHubWebhookWorkflowRunRequestedWorkflowRunBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunRequestedWorkflowRunBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookWorkflowRunRequestedWorkflowRunBuilder jobsUrl(final String jobsUrl) {
        this.jobsUrl = jobsUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunRequestedWorkflowRunBuilder logsUrl(final String logsUrl) {
        this.logsUrl = logsUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunRequestedWorkflowRunBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookWorkflowRunRequestedWorkflowRunBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookWorkflowRunRequestedWorkflowRunBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubWebhookWorkflowRunRequestedWorkflowRunBuilder previousAttemptUrl(final String previousAttemptUrl) {
        this.previousAttemptUrl = previousAttemptUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunRequestedWorkflowRunBuilder pullRequests(final List<GitHubWebhookWorkflowRunPullRequest> pullRequests) {
        this.pullRequests = pullRequests;
        return this;
    }

    public GitHubWebhookWorkflowRunRequestedWorkflowRunBuilder referencedWorkflows(final List<GitHubWebhookDeploymentWorkflowRunReferencedWorkflow> referencedWorkflows) {
        this.referencedWorkflows = referencedWorkflows;
        return this;
    }

    public GitHubWebhookWorkflowRunRequestedWorkflowRunBuilder repository(final GitHubWebhookRepositoryLite repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookWorkflowRunRequestedWorkflowRunBuilder rerunUrl(final String rerunUrl) {
        this.rerunUrl = rerunUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunRequestedWorkflowRunBuilder runAttempt(final int runAttempt) {
        this.runAttempt = runAttempt;
        return this;
    }

    public GitHubWebhookWorkflowRunRequestedWorkflowRunBuilder runNumber(final int runNumber) {
        this.runNumber = runNumber;
        return this;
    }

    public GitHubWebhookWorkflowRunRequestedWorkflowRunBuilder runStartedAt(final Instant runStartedAt) {
        this.runStartedAt = runStartedAt;
        return this;
    }

    public GitHubWebhookWorkflowRunRequestedWorkflowRunBuilder status(final GitHubWebhookWorkflowRunStatus status) {
        this.status = status;
        return this;
    }

    public GitHubWebhookWorkflowRunRequestedWorkflowRunBuilder triggeringActor(final GitHubWebhookUser triggeringActor) {
        this.triggeringActor = triggeringActor;
        return this;
    }

    public GitHubWebhookWorkflowRunRequestedWorkflowRunBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookWorkflowRunRequestedWorkflowRunBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookWorkflowRunRequestedWorkflowRunBuilder workflowId(final long workflowId) {
        this.workflowId = workflowId;
        return this;
    }

    public GitHubWebhookWorkflowRunRequestedWorkflowRunBuilder workflowUrl(final String workflowUrl) {
        this.workflowUrl = workflowUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunRequestedWorkflowRunBuilder displayTitle(final String displayTitle) {
        this.displayTitle = displayTitle;
        return this;
    }

    public GitHubWebhookWorkflowRunRequestedWorkflowRun build() {
        return new GitHubWebhookWorkflowRunRequestedWorkflowRun(actor, artifactsUrl, cancelUrl, checkSuiteId, checkSuiteNodeId, checkSuiteUrl, conclusion, createdAt, event, headBranch, headCommit, headRepository, headSha, htmlUrl, id, jobsUrl, logsUrl, name, nodeId, path, previousAttemptUrl, pullRequests, referencedWorkflows, repository, rerunUrl, runAttempt, runNumber, runStartedAt, status, triggeringActor, updatedAt, url, workflowId, workflowUrl, displayTitle);
    }
}
