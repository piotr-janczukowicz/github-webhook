package io.github.piotr_janczukowicz.github.webhook.workflowjob;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Generated
public final class GitHubWebhookWorkflowJobBuilder {

    private String checkRunUrl;
    private Instant completedAt;
    private GitHubWebhookWorkflowJobConclusion conclusion;
    private Instant createdAt;
    private String headSha;
    private String htmlUrl;
    private long id;
    private List<@Nullable String> labels;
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
    private List<@Nullable GitHubWebhookWorkflowStep> steps;
    private String url;

    private GitHubWebhookWorkflowJobBuilder() {}

    public static GitHubWebhookWorkflowJobBuilder builder() {
        return new GitHubWebhookWorkflowJobBuilder();
    }

    public static GitHubWebhookWorkflowJobBuilder builder(final GitHubWebhookWorkflowJob from) {
        return new GitHubWebhookWorkflowJobBuilder()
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

    public GitHubWebhookWorkflowJobBuilder checkRunUrl(final String checkRunUrl) {
        this.checkRunUrl = checkRunUrl;
        return this;
    }

    public GitHubWebhookWorkflowJobBuilder completedAt(final Instant completedAt) {
        this.completedAt = completedAt;
        return this;
    }

    public GitHubWebhookWorkflowJobBuilder conclusion(final GitHubWebhookWorkflowJobConclusion conclusion) {
        this.conclusion = conclusion;
        return this;
    }

    public GitHubWebhookWorkflowJobBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookWorkflowJobBuilder headSha(final String headSha) {
        this.headSha = headSha;
        return this;
    }

    public GitHubWebhookWorkflowJobBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookWorkflowJobBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookWorkflowJobBuilder labels(final List<@Nullable String> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubWebhookWorkflowJobBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookWorkflowJobBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookWorkflowJobBuilder runAttempt(final int runAttempt) {
        this.runAttempt = runAttempt;
        return this;
    }

    public GitHubWebhookWorkflowJobBuilder runId(final long runId) {
        this.runId = runId;
        return this;
    }

    public GitHubWebhookWorkflowJobBuilder runUrl(final String runUrl) {
        this.runUrl = runUrl;
        return this;
    }

    public GitHubWebhookWorkflowJobBuilder runnerGroupId(final Long runnerGroupId) {
        this.runnerGroupId = runnerGroupId;
        return this;
    }

    public GitHubWebhookWorkflowJobBuilder runnerGroupName(final String runnerGroupName) {
        this.runnerGroupName = runnerGroupName;
        return this;
    }

    public GitHubWebhookWorkflowJobBuilder runnerId(final Long runnerId) {
        this.runnerId = runnerId;
        return this;
    }

    public GitHubWebhookWorkflowJobBuilder runnerName(final String runnerName) {
        this.runnerName = runnerName;
        return this;
    }

    public GitHubWebhookWorkflowJobBuilder startedAt(final Instant startedAt) {
        this.startedAt = startedAt;
        return this;
    }

    public GitHubWebhookWorkflowJobBuilder status(final GitHubWebhookWorkflowJobStatus status) {
        this.status = status;
        return this;
    }

    public GitHubWebhookWorkflowJobBuilder headBranch(final String headBranch) {
        this.headBranch = headBranch;
        return this;
    }

    public GitHubWebhookWorkflowJobBuilder workflowName(final String workflowName) {
        this.workflowName = workflowName;
        return this;
    }

    public GitHubWebhookWorkflowJobBuilder steps(final List<@Nullable GitHubWebhookWorkflowStep> steps) {
        this.steps = steps;
        return this;
    }

    public GitHubWebhookWorkflowJobBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookWorkflowJob build() {
        return new GitHubWebhookWorkflowJob(checkRunUrl, completedAt, conclusion, createdAt, headSha, htmlUrl, id, labels, name, nodeId, runAttempt, runId, runUrl, runnerGroupId, runnerGroupName, runnerId, runnerName, startedAt, status, headBranch, workflowName, steps, url);
    }
}
