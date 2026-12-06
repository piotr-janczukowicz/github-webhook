package io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookPublicMonitoringAlertWebhookAttributionCommitBlobUrlBuilder {

    private String path;
    private int startLine;
    private int endLine;
    private int startColumn;
    private int endColumn;
    private String blobSha;
    private String blobUrl;
    private String commitSha;
    private String commitUrl;
    private String htmlUrl;

    private GitHubWebhookPublicMonitoringAlertWebhookAttributionCommitBlobUrlBuilder() {}

    public static GitHubWebhookPublicMonitoringAlertWebhookAttributionCommitBlobUrlBuilder builder() {
        return new GitHubWebhookPublicMonitoringAlertWebhookAttributionCommitBlobUrlBuilder();
    }

    public static GitHubWebhookPublicMonitoringAlertWebhookAttributionCommitBlobUrlBuilder builder(final GitHubWebhookPublicMonitoringAlertWebhookAttributionCommitBlobUrl from) {
        return new GitHubWebhookPublicMonitoringAlertWebhookAttributionCommitBlobUrlBuilder()
                .path(from.path())
                .startLine(from.startLine())
                .endLine(from.endLine())
                .startColumn(from.startColumn())
                .endColumn(from.endColumn())
                .blobSha(from.blobSha())
                .blobUrl(from.blobUrl())
                .commitSha(from.commitSha())
                .commitUrl(from.commitUrl())
                .htmlUrl(from.htmlUrl());
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionCommitBlobUrlBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionCommitBlobUrlBuilder startLine(final int startLine) {
        this.startLine = startLine;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionCommitBlobUrlBuilder endLine(final int endLine) {
        this.endLine = endLine;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionCommitBlobUrlBuilder startColumn(final int startColumn) {
        this.startColumn = startColumn;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionCommitBlobUrlBuilder endColumn(final int endColumn) {
        this.endColumn = endColumn;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionCommitBlobUrlBuilder blobSha(final String blobSha) {
        this.blobSha = blobSha;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionCommitBlobUrlBuilder blobUrl(final String blobUrl) {
        this.blobUrl = blobUrl;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionCommitBlobUrlBuilder commitSha(final String commitSha) {
        this.commitSha = commitSha;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionCommitBlobUrlBuilder commitUrl(final String commitUrl) {
        this.commitUrl = commitUrl;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionCommitBlobUrlBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionCommitBlobUrl build() {
        return new GitHubWebhookPublicMonitoringAlertWebhookAttributionCommitBlobUrl(path, startLine, endLine, startColumn, endColumn, blobSha, blobUrl, commitSha, commitUrl, htmlUrl);
    }
}
