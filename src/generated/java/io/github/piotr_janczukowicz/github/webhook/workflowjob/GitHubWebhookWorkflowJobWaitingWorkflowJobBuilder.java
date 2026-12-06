package io.github.piotr_janczukowicz.github.webhook.workflowjob;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubWebhookWorkflowJobWaitingWorkflowJobBuilder {

    private String checkRunUrl;
    private Instant completedAt;
    private String conclusion;
    private Instant createdAt;
    private String headSha;
    private String htmlUrl;
    private long id;
    private List<String> labels;
    private String name;
    private String nodeId;
    private int runAttempt;
    private long runId;
    private String runUrl;
    private Long runnerGroupId;
    private String runnerGroupName;
    private Long runnerId;
    private String runnerName;
    private Instant startedAt;
    private String headBranch;
    private String workflowName;
    private GitHubWebhookWorkflowJobStatus status;
    private List<GitHubWebhookWorkflowJobWaitingWorkflowJobStep> steps;
    private String url;

    private GitHubWebhookWorkflowJobWaitingWorkflowJobBuilder() {}

    public static GitHubWebhookWorkflowJobWaitingWorkflowJobBuilder builder() {
        return new GitHubWebhookWorkflowJobWaitingWorkflowJobBuilder();
    }

    public static GitHubWebhookWorkflowJobWaitingWorkflowJobBuilder builder(final GitHubWebhookWorkflowJobWaitingWorkflowJob from) {
        return new GitHubWebhookWorkflowJobWaitingWorkflowJobBuilder()
                .checkRunUrl(from.checkRunUrl())
                .completedAt(from.completedAt())
                .conclusion(from.conclusion())
                .createdAt(from.createdAt())
                .headSha(from.headSha())
                .htmlUrl(from.htmlUrl())
                .id(from.id())
                .labels(from.labels())
                .name(from.name())
                .nodeId(from.nodeId())
                .runAttempt(from.runAttempt())
                .runId(from.runId())
                .runUrl(from.runUrl())
                .runnerGroupId(from.runnerGroupId())
                .runnerGroupName(from.runnerGroupName())
                .runnerId(from.runnerId())
                .runnerName(from.runnerName())
                .startedAt(from.startedAt())
                .headBranch(from.headBranch())
                .workflowName(from.workflowName())
                .status(from.status())
                .steps(from.steps())
                .url(from.url());
    }

    public GitHubWebhookWorkflowJobWaitingWorkflowJobBuilder checkRunUrl(final String checkRunUrl) {
        this.checkRunUrl = checkRunUrl;
        return this;
    }

    public GitHubWebhookWorkflowJobWaitingWorkflowJobBuilder completedAt(final Instant completedAt) {
        this.completedAt = completedAt;
        return this;
    }

    public GitHubWebhookWorkflowJobWaitingWorkflowJobBuilder conclusion(final String conclusion) {
        this.conclusion = conclusion;
        return this;
    }

    public GitHubWebhookWorkflowJobWaitingWorkflowJobBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookWorkflowJobWaitingWorkflowJobBuilder headSha(final String headSha) {
        this.headSha = headSha;
        return this;
    }

    public GitHubWebhookWorkflowJobWaitingWorkflowJobBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookWorkflowJobWaitingWorkflowJobBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookWorkflowJobWaitingWorkflowJobBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubWebhookWorkflowJobWaitingWorkflowJobBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookWorkflowJobWaitingWorkflowJobBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookWorkflowJobWaitingWorkflowJobBuilder runAttempt(final int runAttempt) {
        this.runAttempt = runAttempt;
        return this;
    }

    public GitHubWebhookWorkflowJobWaitingWorkflowJobBuilder runId(final long runId) {
        this.runId = runId;
        return this;
    }

    public GitHubWebhookWorkflowJobWaitingWorkflowJobBuilder runUrl(final String runUrl) {
        this.runUrl = runUrl;
        return this;
    }

    public GitHubWebhookWorkflowJobWaitingWorkflowJobBuilder runnerGroupId(final Long runnerGroupId) {
        this.runnerGroupId = runnerGroupId;
        return this;
    }

    public GitHubWebhookWorkflowJobWaitingWorkflowJobBuilder runnerGroupName(final String runnerGroupName) {
        this.runnerGroupName = runnerGroupName;
        return this;
    }

    public GitHubWebhookWorkflowJobWaitingWorkflowJobBuilder runnerId(final Long runnerId) {
        this.runnerId = runnerId;
        return this;
    }

    public GitHubWebhookWorkflowJobWaitingWorkflowJobBuilder runnerName(final String runnerName) {
        this.runnerName = runnerName;
        return this;
    }

    public GitHubWebhookWorkflowJobWaitingWorkflowJobBuilder startedAt(final Instant startedAt) {
        this.startedAt = startedAt;
        return this;
    }

    public GitHubWebhookWorkflowJobWaitingWorkflowJobBuilder headBranch(final String headBranch) {
        this.headBranch = headBranch;
        return this;
    }

    public GitHubWebhookWorkflowJobWaitingWorkflowJobBuilder workflowName(final String workflowName) {
        this.workflowName = workflowName;
        return this;
    }

    public GitHubWebhookWorkflowJobWaitingWorkflowJobBuilder status(final GitHubWebhookWorkflowJobStatus status) {
        this.status = status;
        return this;
    }

    public GitHubWebhookWorkflowJobWaitingWorkflowJobBuilder steps(final List<GitHubWebhookWorkflowJobWaitingWorkflowJobStep> steps) {
        this.steps = steps;
        return this;
    }

    public GitHubWebhookWorkflowJobWaitingWorkflowJobBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookWorkflowJobWaitingWorkflowJob build() {
        return new GitHubWebhookWorkflowJobWaitingWorkflowJob(checkRunUrl, completedAt, conclusion, createdAt, headSha, htmlUrl, id, labels, name, nodeId, runAttempt, runId, runUrl, runnerGroupId, runnerGroupName, runnerId, runnerName, startedAt, headBranch, workflowName, status, steps, url);
    }
}
