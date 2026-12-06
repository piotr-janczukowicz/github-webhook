package io.github.piotr_janczukowicz.github.webhook.workflowrun;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDeploymentWorkflowRunReferencedWorkflow;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleCommit;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Generated
public final class GitHubWebhookWorkflowRunBuilder {

    private GitHubWebhookUser actor;
    private String artifactsUrl;
    private String cancelUrl;
    private long checkSuiteId;
    private String checkSuiteNodeId;
    private String checkSuiteUrl;
    private GitHubWebhookWorkflowRunConclusion conclusion;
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
    private List<@Nullable GitHubWebhookWorkflowRunPullRequest> pullRequests;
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

    private GitHubWebhookWorkflowRunBuilder() {}

    public static GitHubWebhookWorkflowRunBuilder builder() {
        return new GitHubWebhookWorkflowRunBuilder();
    }

    public static GitHubWebhookWorkflowRunBuilder builder(final GitHubWebhookWorkflowRun from) {
        return new GitHubWebhookWorkflowRunBuilder()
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

    public GitHubWebhookWorkflowRunBuilder actor(final GitHubWebhookUser actor) {
        this.actor = actor;
        return this;
    }

    public GitHubWebhookWorkflowRunBuilder artifactsUrl(final String artifactsUrl) {
        this.artifactsUrl = artifactsUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunBuilder cancelUrl(final String cancelUrl) {
        this.cancelUrl = cancelUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunBuilder checkSuiteId(final long checkSuiteId) {
        this.checkSuiteId = checkSuiteId;
        return this;
    }

    public GitHubWebhookWorkflowRunBuilder checkSuiteNodeId(final String checkSuiteNodeId) {
        this.checkSuiteNodeId = checkSuiteNodeId;
        return this;
    }

    public GitHubWebhookWorkflowRunBuilder checkSuiteUrl(final String checkSuiteUrl) {
        this.checkSuiteUrl = checkSuiteUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunBuilder conclusion(final GitHubWebhookWorkflowRunConclusion conclusion) {
        this.conclusion = conclusion;
        return this;
    }

    public GitHubWebhookWorkflowRunBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookWorkflowRunBuilder event(final String event) {
        this.event = event;
        return this;
    }

    public GitHubWebhookWorkflowRunBuilder headBranch(final String headBranch) {
        this.headBranch = headBranch;
        return this;
    }

    public GitHubWebhookWorkflowRunBuilder headCommit(final GitHubWebhookSimpleCommit headCommit) {
        this.headCommit = headCommit;
        return this;
    }

    public GitHubWebhookWorkflowRunBuilder headRepository(final GitHubWebhookRepositoryLite headRepository) {
        this.headRepository = headRepository;
        return this;
    }

    public GitHubWebhookWorkflowRunBuilder headSha(final String headSha) {
        this.headSha = headSha;
        return this;
    }

    public GitHubWebhookWorkflowRunBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookWorkflowRunBuilder jobsUrl(final String jobsUrl) {
        this.jobsUrl = jobsUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunBuilder logsUrl(final String logsUrl) {
        this.logsUrl = logsUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookWorkflowRunBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookWorkflowRunBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubWebhookWorkflowRunBuilder previousAttemptUrl(final String previousAttemptUrl) {
        this.previousAttemptUrl = previousAttemptUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunBuilder pullRequests(final List<@Nullable GitHubWebhookWorkflowRunPullRequest> pullRequests) {
        this.pullRequests = pullRequests;
        return this;
    }

    public GitHubWebhookWorkflowRunBuilder referencedWorkflows(final List<GitHubWebhookDeploymentWorkflowRunReferencedWorkflow> referencedWorkflows) {
        this.referencedWorkflows = referencedWorkflows;
        return this;
    }

    public GitHubWebhookWorkflowRunBuilder repository(final GitHubWebhookRepositoryLite repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookWorkflowRunBuilder rerunUrl(final String rerunUrl) {
        this.rerunUrl = rerunUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunBuilder runAttempt(final int runAttempt) {
        this.runAttempt = runAttempt;
        return this;
    }

    public GitHubWebhookWorkflowRunBuilder runNumber(final int runNumber) {
        this.runNumber = runNumber;
        return this;
    }

    public GitHubWebhookWorkflowRunBuilder runStartedAt(final Instant runStartedAt) {
        this.runStartedAt = runStartedAt;
        return this;
    }

    public GitHubWebhookWorkflowRunBuilder status(final GitHubWebhookWorkflowRunStatus status) {
        this.status = status;
        return this;
    }

    public GitHubWebhookWorkflowRunBuilder triggeringActor(final GitHubWebhookUser triggeringActor) {
        this.triggeringActor = triggeringActor;
        return this;
    }

    public GitHubWebhookWorkflowRunBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookWorkflowRunBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookWorkflowRunBuilder workflowId(final long workflowId) {
        this.workflowId = workflowId;
        return this;
    }

    public GitHubWebhookWorkflowRunBuilder workflowUrl(final String workflowUrl) {
        this.workflowUrl = workflowUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunBuilder displayTitle(final String displayTitle) {
        this.displayTitle = displayTitle;
        return this;
    }

    public GitHubWebhookWorkflowRun build() {
        return new GitHubWebhookWorkflowRun(actor, artifactsUrl, cancelUrl, checkSuiteId, checkSuiteNodeId, checkSuiteUrl, conclusion, createdAt, event, headBranch, headCommit, headRepository, headSha, htmlUrl, id, jobsUrl, logsUrl, name, nodeId, path, previousAttemptUrl, pullRequests, referencedWorkflows, repository, rerunUrl, runAttempt, runNumber, runStartedAt, status, triggeringActor, updatedAt, url, workflowId, workflowUrl, displayTitle);
    }
}
