package io.github.piotr_janczukowicz.github.webhook.workflowrun;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCheckSuiteCompletedCheckSuiteStatus;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDeploymentWorkflowRunReferencedWorkflow;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleCommit;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUserWithoutViewType;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Generated
public final class GitHubWebhookWorkflowRunInProgressWorkflowRunBuilder {

    private GitHubWebhookUserWithoutViewType actor;
    private String artifactsUrl;
    private String cancelUrl;
    private long checkSuiteId;
    private String checkSuiteNodeId;
    private String checkSuiteUrl;
    private GitHubWebhookWorkflowRunInProgressWorkflowRunConclusion conclusion;
    private Instant createdAt;
    private String event;
    private String headBranch;
    private GitHubWebhookSimpleCommit headCommit;
    private GitHubWebhookWorkflowRunInProgressWorkflowRunHeadRepository headRepository;
    private String headSha;
    private String htmlUrl;
    private long id;
    private String jobsUrl;
    private String logsUrl;
    private String name;
    private String nodeId;
    private String path;
    private String previousAttemptUrl;
    private List<@Nullable GitHubWebhookWorkflowRunPullRequest> pullRequests;
    private List<GitHubWebhookDeploymentWorkflowRunReferencedWorkflow> referencedWorkflows;
    private GitHubWebhookWorkflowRunInProgressWorkflowRunRepository repository;
    private String rerunUrl;
    private int runAttempt;
    private int runNumber;
    private Instant runStartedAt;
    private GitHubWebhookCheckSuiteCompletedCheckSuiteStatus status;
    private GitHubWebhookUserWithoutViewType triggeringActor;
    private Instant updatedAt;
    private String url;
    private long workflowId;
    private String workflowUrl;

    private GitHubWebhookWorkflowRunInProgressWorkflowRunBuilder() {}

    public static GitHubWebhookWorkflowRunInProgressWorkflowRunBuilder builder() {
        return new GitHubWebhookWorkflowRunInProgressWorkflowRunBuilder();
    }

    public static GitHubWebhookWorkflowRunInProgressWorkflowRunBuilder builder(final GitHubWebhookWorkflowRunInProgressWorkflowRun from) {
        return new GitHubWebhookWorkflowRunInProgressWorkflowRunBuilder()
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
                .workflowUrl(from.workflowUrl());
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunBuilder actor(final GitHubWebhookUserWithoutViewType actor) {
        this.actor = actor;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunBuilder artifactsUrl(final String artifactsUrl) {
        this.artifactsUrl = artifactsUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunBuilder cancelUrl(final String cancelUrl) {
        this.cancelUrl = cancelUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunBuilder checkSuiteId(final long checkSuiteId) {
        this.checkSuiteId = checkSuiteId;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunBuilder checkSuiteNodeId(final String checkSuiteNodeId) {
        this.checkSuiteNodeId = checkSuiteNodeId;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunBuilder checkSuiteUrl(final String checkSuiteUrl) {
        this.checkSuiteUrl = checkSuiteUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunBuilder conclusion(final GitHubWebhookWorkflowRunInProgressWorkflowRunConclusion conclusion) {
        this.conclusion = conclusion;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunBuilder event(final String event) {
        this.event = event;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunBuilder headBranch(final String headBranch) {
        this.headBranch = headBranch;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunBuilder headCommit(final GitHubWebhookSimpleCommit headCommit) {
        this.headCommit = headCommit;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunBuilder headRepository(final GitHubWebhookWorkflowRunInProgressWorkflowRunHeadRepository headRepository) {
        this.headRepository = headRepository;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunBuilder headSha(final String headSha) {
        this.headSha = headSha;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunBuilder jobsUrl(final String jobsUrl) {
        this.jobsUrl = jobsUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunBuilder logsUrl(final String logsUrl) {
        this.logsUrl = logsUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunBuilder previousAttemptUrl(final String previousAttemptUrl) {
        this.previousAttemptUrl = previousAttemptUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunBuilder pullRequests(final List<@Nullable GitHubWebhookWorkflowRunPullRequest> pullRequests) {
        this.pullRequests = pullRequests;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunBuilder referencedWorkflows(final List<GitHubWebhookDeploymentWorkflowRunReferencedWorkflow> referencedWorkflows) {
        this.referencedWorkflows = referencedWorkflows;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunBuilder repository(final GitHubWebhookWorkflowRunInProgressWorkflowRunRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunBuilder rerunUrl(final String rerunUrl) {
        this.rerunUrl = rerunUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunBuilder runAttempt(final int runAttempt) {
        this.runAttempt = runAttempt;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunBuilder runNumber(final int runNumber) {
        this.runNumber = runNumber;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunBuilder runStartedAt(final Instant runStartedAt) {
        this.runStartedAt = runStartedAt;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunBuilder status(final GitHubWebhookCheckSuiteCompletedCheckSuiteStatus status) {
        this.status = status;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunBuilder triggeringActor(final GitHubWebhookUserWithoutViewType triggeringActor) {
        this.triggeringActor = triggeringActor;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunBuilder workflowId(final long workflowId) {
        this.workflowId = workflowId;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunBuilder workflowUrl(final String workflowUrl) {
        this.workflowUrl = workflowUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRun build() {
        return new GitHubWebhookWorkflowRunInProgressWorkflowRun(actor, artifactsUrl, cancelUrl, checkSuiteId, checkSuiteNodeId, checkSuiteUrl, conclusion, createdAt, event, headBranch, headCommit, headRepository, headSha, htmlUrl, id, jobsUrl, logsUrl, name, nodeId, path, previousAttemptUrl, pullRequests, referencedWorkflows, repository, rerunUrl, runAttempt, runNumber, runStartedAt, status, triggeringActor, updatedAt, url, workflowId, workflowUrl);
    }
}
