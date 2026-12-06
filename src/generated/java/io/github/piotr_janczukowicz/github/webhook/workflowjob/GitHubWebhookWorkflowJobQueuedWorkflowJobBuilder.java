package io.github.piotr_janczukowicz.github.webhook.workflowjob;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubWebhookWorkflowJobQueuedWorkflowJobBuilder {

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
    private GitHubWebhookWorkflowJobStatus status;
    private String headBranch;
    private String workflowName;
    private List<GitHubWebhookWorkflowJobQueuedWorkflowJobStep> steps;
    private String url;

    private GitHubWebhookWorkflowJobQueuedWorkflowJobBuilder() {}

    public static GitHubWebhookWorkflowJobQueuedWorkflowJobBuilder builder() {
        return new GitHubWebhookWorkflowJobQueuedWorkflowJobBuilder();
    }

    public static GitHubWebhookWorkflowJobQueuedWorkflowJobBuilder builder(final GitHubWebhookWorkflowJobQueuedWorkflowJob from) {
        return new GitHubWebhookWorkflowJobQueuedWorkflowJobBuilder()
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
                .status(from.status())
                .headBranch(from.headBranch())
                .workflowName(from.workflowName())
                .steps(from.steps())
                .url(from.url());
    }

    public GitHubWebhookWorkflowJobQueuedWorkflowJobBuilder checkRunUrl(final String checkRunUrl) {
        this.checkRunUrl = checkRunUrl;
        return this;
    }

    public GitHubWebhookWorkflowJobQueuedWorkflowJobBuilder completedAt(final Instant completedAt) {
        this.completedAt = completedAt;
        return this;
    }

    public GitHubWebhookWorkflowJobQueuedWorkflowJobBuilder conclusion(final String conclusion) {
        this.conclusion = conclusion;
        return this;
    }

    public GitHubWebhookWorkflowJobQueuedWorkflowJobBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookWorkflowJobQueuedWorkflowJobBuilder headSha(final String headSha) {
        this.headSha = headSha;
        return this;
    }

    public GitHubWebhookWorkflowJobQueuedWorkflowJobBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookWorkflowJobQueuedWorkflowJobBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookWorkflowJobQueuedWorkflowJobBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubWebhookWorkflowJobQueuedWorkflowJobBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookWorkflowJobQueuedWorkflowJobBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookWorkflowJobQueuedWorkflowJobBuilder runAttempt(final int runAttempt) {
        this.runAttempt = runAttempt;
        return this;
    }

    public GitHubWebhookWorkflowJobQueuedWorkflowJobBuilder runId(final long runId) {
        this.runId = runId;
        return this;
    }

    public GitHubWebhookWorkflowJobQueuedWorkflowJobBuilder runUrl(final String runUrl) {
        this.runUrl = runUrl;
        return this;
    }

    public GitHubWebhookWorkflowJobQueuedWorkflowJobBuilder runnerGroupId(final Long runnerGroupId) {
        this.runnerGroupId = runnerGroupId;
        return this;
    }

    public GitHubWebhookWorkflowJobQueuedWorkflowJobBuilder runnerGroupName(final String runnerGroupName) {
        this.runnerGroupName = runnerGroupName;
        return this;
    }

    public GitHubWebhookWorkflowJobQueuedWorkflowJobBuilder runnerId(final Long runnerId) {
        this.runnerId = runnerId;
        return this;
    }

    public GitHubWebhookWorkflowJobQueuedWorkflowJobBuilder runnerName(final String runnerName) {
        this.runnerName = runnerName;
        return this;
    }

    public GitHubWebhookWorkflowJobQueuedWorkflowJobBuilder startedAt(final Instant startedAt) {
        this.startedAt = startedAt;
        return this;
    }

    public GitHubWebhookWorkflowJobQueuedWorkflowJobBuilder status(final GitHubWebhookWorkflowJobStatus status) {
        this.status = status;
        return this;
    }

    public GitHubWebhookWorkflowJobQueuedWorkflowJobBuilder headBranch(final String headBranch) {
        this.headBranch = headBranch;
        return this;
    }

    public GitHubWebhookWorkflowJobQueuedWorkflowJobBuilder workflowName(final String workflowName) {
        this.workflowName = workflowName;
        return this;
    }

    public GitHubWebhookWorkflowJobQueuedWorkflowJobBuilder steps(final List<GitHubWebhookWorkflowJobQueuedWorkflowJobStep> steps) {
        this.steps = steps;
        return this;
    }

    public GitHubWebhookWorkflowJobQueuedWorkflowJobBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookWorkflowJobQueuedWorkflowJob build() {
        return new GitHubWebhookWorkflowJobQueuedWorkflowJob(checkRunUrl, completedAt, conclusion, createdAt, headSha, htmlUrl, id, labels, name, nodeId, runAttempt, runId, runUrl, runnerGroupId, runnerGroupName, runnerId, runnerName, startedAt, status, headBranch, workflowName, steps, url);
    }
}
