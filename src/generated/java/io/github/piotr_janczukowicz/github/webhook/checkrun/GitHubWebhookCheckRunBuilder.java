package io.github.piotr_janczukowicz.github.webhook.checkrun;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCheckRunPullRequest;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIntegration;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubWebhookCheckRunBuilder {

    private GitHubWebhookIntegration app;
    private GitHubWebhookCheckRunCheckSuite checkSuite;
    private Instant completedAt;
    private GitHubWebhookCheckRunConclusion conclusion;
    private GitHubWebhookDeployment deployment;
    private String detailsUrl;
    private String externalId;
    private String headSha;
    private String htmlUrl;
    private long id;
    private String name;
    private String nodeId;
    private GitHubWebhookCheckRunOutput output;
    private List<GitHubWebhookCheckRunPullRequest> pullRequests;
    private Instant startedAt;
    private GitHubWebhookCheckRunStatus status;
    private String url;

    private GitHubWebhookCheckRunBuilder() {}

    public static GitHubWebhookCheckRunBuilder builder() {
        return new GitHubWebhookCheckRunBuilder();
    }

    public static GitHubWebhookCheckRunBuilder builder(final GitHubWebhookCheckRun from) {
        return new GitHubWebhookCheckRunBuilder()
                .app(from.app())
                .checkSuite(from.checkSuite())
                .completedAt(from.completedAt())
                .conclusion(from.conclusion())
                .deployment(from.deployment())
                .detailsUrl(from.detailsUrl())
                .externalId(from.externalId())
                .headSha(from.headSha())
                .htmlUrl(from.htmlUrl())
                .id(from.id())
                .name(from.name())
                .nodeId(from.nodeId())
                .output(from.output())
                .pullRequests(from.pullRequests())
                .startedAt(from.startedAt())
                .status(from.status())
                .url(from.url());
    }

    public GitHubWebhookCheckRunBuilder app(final GitHubWebhookIntegration app) {
        this.app = app;
        return this;
    }

    public GitHubWebhookCheckRunBuilder checkSuite(final GitHubWebhookCheckRunCheckSuite checkSuite) {
        this.checkSuite = checkSuite;
        return this;
    }

    public GitHubWebhookCheckRunBuilder completedAt(final Instant completedAt) {
        this.completedAt = completedAt;
        return this;
    }

    public GitHubWebhookCheckRunBuilder conclusion(final GitHubWebhookCheckRunConclusion conclusion) {
        this.conclusion = conclusion;
        return this;
    }

    public GitHubWebhookCheckRunBuilder deployment(final GitHubWebhookDeployment deployment) {
        this.deployment = deployment;
        return this;
    }

    public GitHubWebhookCheckRunBuilder detailsUrl(final String detailsUrl) {
        this.detailsUrl = detailsUrl;
        return this;
    }

    public GitHubWebhookCheckRunBuilder externalId(final String externalId) {
        this.externalId = externalId;
        return this;
    }

    public GitHubWebhookCheckRunBuilder headSha(final String headSha) {
        this.headSha = headSha;
        return this;
    }

    public GitHubWebhookCheckRunBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookCheckRunBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookCheckRunBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookCheckRunBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookCheckRunBuilder output(final GitHubWebhookCheckRunOutput output) {
        this.output = output;
        return this;
    }

    public GitHubWebhookCheckRunBuilder pullRequests(final List<GitHubWebhookCheckRunPullRequest> pullRequests) {
        this.pullRequests = pullRequests;
        return this;
    }

    public GitHubWebhookCheckRunBuilder startedAt(final Instant startedAt) {
        this.startedAt = startedAt;
        return this;
    }

    public GitHubWebhookCheckRunBuilder status(final GitHubWebhookCheckRunStatus status) {
        this.status = status;
        return this;
    }

    public GitHubWebhookCheckRunBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookCheckRun build() {
        return new GitHubWebhookCheckRun(app, checkSuite, completedAt, conclusion, deployment, detailsUrl, externalId, headSha, htmlUrl, id, name, nodeId, output, pullRequests, startedAt, status, url);
    }
}
