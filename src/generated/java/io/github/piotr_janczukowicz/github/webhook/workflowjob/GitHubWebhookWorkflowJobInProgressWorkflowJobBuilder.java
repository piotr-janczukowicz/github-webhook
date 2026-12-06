package io.github.piotr_janczukowicz.github.webhook.workflowjob;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubWebhookWorkflowJobInProgressWorkflowJobBuilder {

    private String checkRunUrl;
    private Instant completedAt;
    private GitHubWebhookWorkflowJobInProgressWorkflowJobConclusion conclusion;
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
    private GitHubWebhookWorkflowJobInProgressWorkflowJobStatus status;
    private String headBranch;
    private String workflowName;
    private List<GitHubWebhookWorkflowJobInProgressWorkflowJobStep> steps;
    private String url;

    private GitHubWebhookWorkflowJobInProgressWorkflowJobBuilder() {}

    public static GitHubWebhookWorkflowJobInProgressWorkflowJobBuilder builder() {
        return new GitHubWebhookWorkflowJobInProgressWorkflowJobBuilder();
    }

    public static GitHubWebhookWorkflowJobInProgressWorkflowJobBuilder builder(final GitHubWebhookWorkflowJobInProgressWorkflowJob from) {
        return new GitHubWebhookWorkflowJobInProgressWorkflowJobBuilder()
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

    public GitHubWebhookWorkflowJobInProgressWorkflowJobBuilder checkRunUrl(final String checkRunUrl) {
        this.checkRunUrl = checkRunUrl;
        return this;
    }

    public GitHubWebhookWorkflowJobInProgressWorkflowJobBuilder completedAt(final Instant completedAt) {
        this.completedAt = completedAt;
        return this;
    }

    public GitHubWebhookWorkflowJobInProgressWorkflowJobBuilder conclusion(final GitHubWebhookWorkflowJobInProgressWorkflowJobConclusion conclusion) {
        this.conclusion = conclusion;
        return this;
    }

    public GitHubWebhookWorkflowJobInProgressWorkflowJobBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookWorkflowJobInProgressWorkflowJobBuilder headSha(final String headSha) {
        this.headSha = headSha;
        return this;
    }

    public GitHubWebhookWorkflowJobInProgressWorkflowJobBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookWorkflowJobInProgressWorkflowJobBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookWorkflowJobInProgressWorkflowJobBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubWebhookWorkflowJobInProgressWorkflowJobBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookWorkflowJobInProgressWorkflowJobBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookWorkflowJobInProgressWorkflowJobBuilder runAttempt(final int runAttempt) {
        this.runAttempt = runAttempt;
        return this;
    }

    public GitHubWebhookWorkflowJobInProgressWorkflowJobBuilder runId(final long runId) {
        this.runId = runId;
        return this;
    }

    public GitHubWebhookWorkflowJobInProgressWorkflowJobBuilder runUrl(final String runUrl) {
        this.runUrl = runUrl;
        return this;
    }

    public GitHubWebhookWorkflowJobInProgressWorkflowJobBuilder runnerGroupId(final Long runnerGroupId) {
        this.runnerGroupId = runnerGroupId;
        return this;
    }

    public GitHubWebhookWorkflowJobInProgressWorkflowJobBuilder runnerGroupName(final String runnerGroupName) {
        this.runnerGroupName = runnerGroupName;
        return this;
    }

    public GitHubWebhookWorkflowJobInProgressWorkflowJobBuilder runnerId(final Long runnerId) {
        this.runnerId = runnerId;
        return this;
    }

    public GitHubWebhookWorkflowJobInProgressWorkflowJobBuilder runnerName(final String runnerName) {
        this.runnerName = runnerName;
        return this;
    }

    public GitHubWebhookWorkflowJobInProgressWorkflowJobBuilder startedAt(final Instant startedAt) {
        this.startedAt = startedAt;
        return this;
    }

    public GitHubWebhookWorkflowJobInProgressWorkflowJobBuilder status(final GitHubWebhookWorkflowJobInProgressWorkflowJobStatus status) {
        this.status = status;
        return this;
    }

    public GitHubWebhookWorkflowJobInProgressWorkflowJobBuilder headBranch(final String headBranch) {
        this.headBranch = headBranch;
        return this;
    }

    public GitHubWebhookWorkflowJobInProgressWorkflowJobBuilder workflowName(final String workflowName) {
        this.workflowName = workflowName;
        return this;
    }

    public GitHubWebhookWorkflowJobInProgressWorkflowJobBuilder steps(final List<GitHubWebhookWorkflowJobInProgressWorkflowJobStep> steps) {
        this.steps = steps;
        return this;
    }

    public GitHubWebhookWorkflowJobInProgressWorkflowJobBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookWorkflowJobInProgressWorkflowJob build() {
        return new GitHubWebhookWorkflowJobInProgressWorkflowJob(checkRunUrl, completedAt, conclusion, createdAt, headSha, htmlUrl, id, labels, name, nodeId, runAttempt, runId, runUrl, runnerGroupId, runnerGroupName, runnerId, runnerName, startedAt, status, headBranch, workflowName, steps, url);
    }
}
