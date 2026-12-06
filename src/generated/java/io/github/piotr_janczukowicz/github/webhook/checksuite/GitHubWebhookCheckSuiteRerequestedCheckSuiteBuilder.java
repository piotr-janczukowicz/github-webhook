package io.github.piotr_janczukowicz.github.webhook.checksuite;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCheckRunPullRequest;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDeploymentWorkflowRunConclusion;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleCommit;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubWebhookCheckSuiteRerequestedCheckSuiteBuilder {

    private String after;
    private GitHubWebhookCheckSuiteRerequestedCheckSuiteApp app;
    private String before;
    private String checkRunsUrl;
    private GitHubWebhookDeploymentWorkflowRunConclusion conclusion;
    private Instant createdAt;
    private String headBranch;
    private GitHubWebhookSimpleCommit headCommit;
    private String headSha;
    private long id;
    private int latestCheckRunsCount;
    private String nodeId;
    private List<GitHubWebhookCheckRunPullRequest> pullRequests;
    private Boolean rerequestable;
    private Boolean runsRerequestable;
    private GitHubWebhookCheckSuiteRequestedCheckSuiteStatus status;
    private Instant updatedAt;
    private String url;

    private GitHubWebhookCheckSuiteRerequestedCheckSuiteBuilder() {}

    public static GitHubWebhookCheckSuiteRerequestedCheckSuiteBuilder builder() {
        return new GitHubWebhookCheckSuiteRerequestedCheckSuiteBuilder();
    }

    public static GitHubWebhookCheckSuiteRerequestedCheckSuiteBuilder builder(final GitHubWebhookCheckSuiteRerequestedCheckSuite from) {
        return new GitHubWebhookCheckSuiteRerequestedCheckSuiteBuilder()
                .after(from.after())
                .app(from.app())
                .before(from.before())
                .checkRunsUrl(from.checkRunsUrl())
                .conclusion(from.conclusion())
                .createdAt(from.createdAt())
                .headBranch(from.headBranch())
                .headCommit(from.headCommit())
                .headSha(from.headSha())
                .id(from.id())
                .latestCheckRunsCount(from.latestCheckRunsCount())
                .nodeId(from.nodeId())
                .pullRequests(from.pullRequests())
                .rerequestable(from.rerequestable())
                .runsRerequestable(from.runsRerequestable())
                .status(from.status())
                .updatedAt(from.updatedAt())
                .url(from.url());
    }

    public GitHubWebhookCheckSuiteRerequestedCheckSuiteBuilder after(final String after) {
        this.after = after;
        return this;
    }

    public GitHubWebhookCheckSuiteRerequestedCheckSuiteBuilder app(final GitHubWebhookCheckSuiteRerequestedCheckSuiteApp app) {
        this.app = app;
        return this;
    }

    public GitHubWebhookCheckSuiteRerequestedCheckSuiteBuilder before(final String before) {
        this.before = before;
        return this;
    }

    public GitHubWebhookCheckSuiteRerequestedCheckSuiteBuilder checkRunsUrl(final String checkRunsUrl) {
        this.checkRunsUrl = checkRunsUrl;
        return this;
    }

    public GitHubWebhookCheckSuiteRerequestedCheckSuiteBuilder conclusion(final GitHubWebhookDeploymentWorkflowRunConclusion conclusion) {
        this.conclusion = conclusion;
        return this;
    }

    public GitHubWebhookCheckSuiteRerequestedCheckSuiteBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookCheckSuiteRerequestedCheckSuiteBuilder headBranch(final String headBranch) {
        this.headBranch = headBranch;
        return this;
    }

    public GitHubWebhookCheckSuiteRerequestedCheckSuiteBuilder headCommit(final GitHubWebhookSimpleCommit headCommit) {
        this.headCommit = headCommit;
        return this;
    }

    public GitHubWebhookCheckSuiteRerequestedCheckSuiteBuilder headSha(final String headSha) {
        this.headSha = headSha;
        return this;
    }

    public GitHubWebhookCheckSuiteRerequestedCheckSuiteBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookCheckSuiteRerequestedCheckSuiteBuilder latestCheckRunsCount(final int latestCheckRunsCount) {
        this.latestCheckRunsCount = latestCheckRunsCount;
        return this;
    }

    public GitHubWebhookCheckSuiteRerequestedCheckSuiteBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookCheckSuiteRerequestedCheckSuiteBuilder pullRequests(final List<GitHubWebhookCheckRunPullRequest> pullRequests) {
        this.pullRequests = pullRequests;
        return this;
    }

    public GitHubWebhookCheckSuiteRerequestedCheckSuiteBuilder rerequestable(final Boolean rerequestable) {
        this.rerequestable = rerequestable;
        return this;
    }

    public GitHubWebhookCheckSuiteRerequestedCheckSuiteBuilder runsRerequestable(final Boolean runsRerequestable) {
        this.runsRerequestable = runsRerequestable;
        return this;
    }

    public GitHubWebhookCheckSuiteRerequestedCheckSuiteBuilder status(final GitHubWebhookCheckSuiteRequestedCheckSuiteStatus status) {
        this.status = status;
        return this;
    }

    public GitHubWebhookCheckSuiteRerequestedCheckSuiteBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookCheckSuiteRerequestedCheckSuiteBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookCheckSuiteRerequestedCheckSuite build() {
        return new GitHubWebhookCheckSuiteRerequestedCheckSuite(after, app, before, checkRunsUrl, conclusion, createdAt, headBranch, headCommit, headSha, id, latestCheckRunsCount, nodeId, pullRequests, rerequestable, runsRerequestable, status, updatedAt, url);
    }
}
