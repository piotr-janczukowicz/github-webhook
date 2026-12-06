package io.github.piotr_janczukowicz.github.webhook.checkrun;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCheckRunPullRequest;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIntegration;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubWebhookCheckRunCheckSuiteBuilder {

    private String after;
    private GitHubWebhookIntegration app;
    private String before;
    private GitHubWebhookCheckRunCheckSuiteConclusion conclusion;
    private Instant createdAt;
    private String headBranch;
    private String headSha;
    private Long id;
    private String nodeId;
    private List<GitHubWebhookCheckRunPullRequest> pullRequests;
    private GitHubWebhookMinimalRepository repository;
    private GitHubWebhookCheckRunCheckSuiteStatus status;
    private Instant updatedAt;
    private String url;

    private GitHubWebhookCheckRunCheckSuiteBuilder() {}

    public static GitHubWebhookCheckRunCheckSuiteBuilder builder() {
        return new GitHubWebhookCheckRunCheckSuiteBuilder();
    }

    public static GitHubWebhookCheckRunCheckSuiteBuilder builder(final GitHubWebhookCheckRunCheckSuite from) {
        return new GitHubWebhookCheckRunCheckSuiteBuilder()
                .after(from.after())
                .app(from.app())
                .before(from.before())
                .conclusion(from.conclusion())
                .createdAt(from.createdAt())
                .headBranch(from.headBranch())
                .headSha(from.headSha())
                .id(from.id())
                .nodeId(from.nodeId())
                .pullRequests(from.pullRequests())
                .repository(from.repository())
                .status(from.status())
                .updatedAt(from.updatedAt())
                .url(from.url());
    }

    public GitHubWebhookCheckRunCheckSuiteBuilder after(final String after) {
        this.after = after;
        return this;
    }

    public GitHubWebhookCheckRunCheckSuiteBuilder app(final GitHubWebhookIntegration app) {
        this.app = app;
        return this;
    }

    public GitHubWebhookCheckRunCheckSuiteBuilder before(final String before) {
        this.before = before;
        return this;
    }

    public GitHubWebhookCheckRunCheckSuiteBuilder conclusion(final GitHubWebhookCheckRunCheckSuiteConclusion conclusion) {
        this.conclusion = conclusion;
        return this;
    }

    public GitHubWebhookCheckRunCheckSuiteBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookCheckRunCheckSuiteBuilder headBranch(final String headBranch) {
        this.headBranch = headBranch;
        return this;
    }

    public GitHubWebhookCheckRunCheckSuiteBuilder headSha(final String headSha) {
        this.headSha = headSha;
        return this;
    }

    public GitHubWebhookCheckRunCheckSuiteBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookCheckRunCheckSuiteBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookCheckRunCheckSuiteBuilder pullRequests(final List<GitHubWebhookCheckRunPullRequest> pullRequests) {
        this.pullRequests = pullRequests;
        return this;
    }

    public GitHubWebhookCheckRunCheckSuiteBuilder repository(final GitHubWebhookMinimalRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookCheckRunCheckSuiteBuilder status(final GitHubWebhookCheckRunCheckSuiteStatus status) {
        this.status = status;
        return this;
    }

    public GitHubWebhookCheckRunCheckSuiteBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookCheckRunCheckSuiteBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookCheckRunCheckSuite build() {
        return new GitHubWebhookCheckRunCheckSuite(after, app, before, conclusion, createdAt, headBranch, headSha, id, nodeId, pullRequests, repository, status, updatedAt, url);
    }
}
