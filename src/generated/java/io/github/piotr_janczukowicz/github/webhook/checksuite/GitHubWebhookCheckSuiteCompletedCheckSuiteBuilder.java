package io.github.piotr_janczukowicz.github.webhook.checksuite;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCheckRunPullRequest;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCheckSuiteCompletedCheckSuiteConclusion;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCheckSuiteCompletedCheckSuiteStatus;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleCommit;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubWebhookCheckSuiteCompletedCheckSuiteBuilder {

    private String after;
    private GitHubWebhookApp app;
    private String before;
    private String checkRunsUrl;
    private GitHubWebhookCheckSuiteCompletedCheckSuiteConclusion conclusion;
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
    private GitHubWebhookCheckSuiteCompletedCheckSuiteStatus status;
    private Instant updatedAt;
    private String url;

    private GitHubWebhookCheckSuiteCompletedCheckSuiteBuilder() {}

    public static GitHubWebhookCheckSuiteCompletedCheckSuiteBuilder builder() {
        return new GitHubWebhookCheckSuiteCompletedCheckSuiteBuilder();
    }

    public static GitHubWebhookCheckSuiteCompletedCheckSuiteBuilder builder(final GitHubWebhookCheckSuiteCompletedCheckSuite from) {
        return new GitHubWebhookCheckSuiteCompletedCheckSuiteBuilder()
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

    public GitHubWebhookCheckSuiteCompletedCheckSuiteBuilder after(final String after) {
        this.after = after;
        return this;
    }

    public GitHubWebhookCheckSuiteCompletedCheckSuiteBuilder app(final GitHubWebhookApp app) {
        this.app = app;
        return this;
    }

    public GitHubWebhookCheckSuiteCompletedCheckSuiteBuilder before(final String before) {
        this.before = before;
        return this;
    }

    public GitHubWebhookCheckSuiteCompletedCheckSuiteBuilder checkRunsUrl(final String checkRunsUrl) {
        this.checkRunsUrl = checkRunsUrl;
        return this;
    }

    public GitHubWebhookCheckSuiteCompletedCheckSuiteBuilder conclusion(final GitHubWebhookCheckSuiteCompletedCheckSuiteConclusion conclusion) {
        this.conclusion = conclusion;
        return this;
    }

    public GitHubWebhookCheckSuiteCompletedCheckSuiteBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookCheckSuiteCompletedCheckSuiteBuilder headBranch(final String headBranch) {
        this.headBranch = headBranch;
        return this;
    }

    public GitHubWebhookCheckSuiteCompletedCheckSuiteBuilder headCommit(final GitHubWebhookSimpleCommit headCommit) {
        this.headCommit = headCommit;
        return this;
    }

    public GitHubWebhookCheckSuiteCompletedCheckSuiteBuilder headSha(final String headSha) {
        this.headSha = headSha;
        return this;
    }

    public GitHubWebhookCheckSuiteCompletedCheckSuiteBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookCheckSuiteCompletedCheckSuiteBuilder latestCheckRunsCount(final int latestCheckRunsCount) {
        this.latestCheckRunsCount = latestCheckRunsCount;
        return this;
    }

    public GitHubWebhookCheckSuiteCompletedCheckSuiteBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookCheckSuiteCompletedCheckSuiteBuilder pullRequests(final List<GitHubWebhookCheckRunPullRequest> pullRequests) {
        this.pullRequests = pullRequests;
        return this;
    }

    public GitHubWebhookCheckSuiteCompletedCheckSuiteBuilder rerequestable(final Boolean rerequestable) {
        this.rerequestable = rerequestable;
        return this;
    }

    public GitHubWebhookCheckSuiteCompletedCheckSuiteBuilder runsRerequestable(final Boolean runsRerequestable) {
        this.runsRerequestable = runsRerequestable;
        return this;
    }

    public GitHubWebhookCheckSuiteCompletedCheckSuiteBuilder status(final GitHubWebhookCheckSuiteCompletedCheckSuiteStatus status) {
        this.status = status;
        return this;
    }

    public GitHubWebhookCheckSuiteCompletedCheckSuiteBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookCheckSuiteCompletedCheckSuiteBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookCheckSuiteCompletedCheckSuite build() {
        return new GitHubWebhookCheckSuiteCompletedCheckSuite(after, app, before, checkRunsUrl, conclusion, createdAt, headBranch, headCommit, headSha, id, latestCheckRunsCount, nodeId, pullRequests, rerequestable, runsRerequestable, status, updatedAt, url);
    }
}
