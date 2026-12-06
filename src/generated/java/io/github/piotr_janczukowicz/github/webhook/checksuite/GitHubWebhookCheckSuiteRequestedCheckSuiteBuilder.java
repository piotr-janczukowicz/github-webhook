package io.github.piotr_janczukowicz.github.webhook.checksuite;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCheckRunPullRequest;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCheckSuiteRequestedCheckSuiteConclusion;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleCommit;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubWebhookCheckSuiteRequestedCheckSuiteBuilder {

    private String after;
    private GitHubWebhookCheckSuiteRequestedCheckSuiteApp app;
    private String before;
    private String checkRunsUrl;
    private GitHubWebhookCheckSuiteRequestedCheckSuiteConclusion conclusion;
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

    private GitHubWebhookCheckSuiteRequestedCheckSuiteBuilder() {}

    public static GitHubWebhookCheckSuiteRequestedCheckSuiteBuilder builder() {
        return new GitHubWebhookCheckSuiteRequestedCheckSuiteBuilder();
    }

    public static GitHubWebhookCheckSuiteRequestedCheckSuiteBuilder builder(final GitHubWebhookCheckSuiteRequestedCheckSuite from) {
        return new GitHubWebhookCheckSuiteRequestedCheckSuiteBuilder()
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

    public GitHubWebhookCheckSuiteRequestedCheckSuiteBuilder after(final String after) {
        this.after = after;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteBuilder app(final GitHubWebhookCheckSuiteRequestedCheckSuiteApp app) {
        this.app = app;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteBuilder before(final String before) {
        this.before = before;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteBuilder checkRunsUrl(final String checkRunsUrl) {
        this.checkRunsUrl = checkRunsUrl;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteBuilder conclusion(final GitHubWebhookCheckSuiteRequestedCheckSuiteConclusion conclusion) {
        this.conclusion = conclusion;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteBuilder headBranch(final String headBranch) {
        this.headBranch = headBranch;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteBuilder headCommit(final GitHubWebhookSimpleCommit headCommit) {
        this.headCommit = headCommit;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteBuilder headSha(final String headSha) {
        this.headSha = headSha;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteBuilder latestCheckRunsCount(final int latestCheckRunsCount) {
        this.latestCheckRunsCount = latestCheckRunsCount;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteBuilder pullRequests(final List<GitHubWebhookCheckRunPullRequest> pullRequests) {
        this.pullRequests = pullRequests;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteBuilder rerequestable(final Boolean rerequestable) {
        this.rerequestable = rerequestable;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteBuilder runsRerequestable(final Boolean runsRerequestable) {
        this.runsRerequestable = runsRerequestable;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteBuilder status(final GitHubWebhookCheckSuiteRequestedCheckSuiteStatus status) {
        this.status = status;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuite build() {
        return new GitHubWebhookCheckSuiteRequestedCheckSuite(after, app, before, checkRunsUrl, conclusion, createdAt, headBranch, headCommit, headSha, id, latestCheckRunsCount, nodeId, pullRequests, rerequestable, runsRerequestable, status, updatedAt, url);
    }
}
