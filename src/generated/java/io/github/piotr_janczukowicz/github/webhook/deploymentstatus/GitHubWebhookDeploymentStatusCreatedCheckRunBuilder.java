package io.github.piotr_janczukowicz.github.webhook.deploymentstatus;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCheckSuiteRequestedCheckSuiteConclusion;
import java.time.Instant;

@Generated
public final class GitHubWebhookDeploymentStatusCreatedCheckRunBuilder {

    private Instant completedAt;
    private GitHubWebhookCheckSuiteRequestedCheckSuiteConclusion conclusion;
    private String detailsUrl;
    private String externalId;
    private String headSha;
    private String htmlUrl;
    private long id;
    private String name;
    private String nodeId;
    private Instant startedAt;
    private GitHubWebhookDeploymentStatusCreatedCheckRunStatus status;
    private String url;

    private GitHubWebhookDeploymentStatusCreatedCheckRunBuilder() {}

    public static GitHubWebhookDeploymentStatusCreatedCheckRunBuilder builder() {
        return new GitHubWebhookDeploymentStatusCreatedCheckRunBuilder();
    }

    public static GitHubWebhookDeploymentStatusCreatedCheckRunBuilder builder(final GitHubWebhookDeploymentStatusCreatedCheckRun from) {
        return new GitHubWebhookDeploymentStatusCreatedCheckRunBuilder()
                .completedAt(from.completedAt())
                .conclusion(from.conclusion())
                .detailsUrl(from.detailsUrl())
                .externalId(from.externalId())
                .headSha(from.headSha())
                .htmlUrl(from.htmlUrl())
                .id(from.id())
                .name(from.name())
                .nodeId(from.nodeId())
                .startedAt(from.startedAt())
                .status(from.status())
                .url(from.url());
    }

    public GitHubWebhookDeploymentStatusCreatedCheckRunBuilder completedAt(final Instant completedAt) {
        this.completedAt = completedAt;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedCheckRunBuilder conclusion(final GitHubWebhookCheckSuiteRequestedCheckSuiteConclusion conclusion) {
        this.conclusion = conclusion;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedCheckRunBuilder detailsUrl(final String detailsUrl) {
        this.detailsUrl = detailsUrl;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedCheckRunBuilder externalId(final String externalId) {
        this.externalId = externalId;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedCheckRunBuilder headSha(final String headSha) {
        this.headSha = headSha;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedCheckRunBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedCheckRunBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedCheckRunBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedCheckRunBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedCheckRunBuilder startedAt(final Instant startedAt) {
        this.startedAt = startedAt;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedCheckRunBuilder status(final GitHubWebhookDeploymentStatusCreatedCheckRunStatus status) {
        this.status = status;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedCheckRunBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedCheckRun build() {
        return new GitHubWebhookDeploymentStatusCreatedCheckRun(completedAt, conclusion, detailsUrl, externalId, headSha, htmlUrl, id, name, nodeId, startedAt, status, url);
    }
}
