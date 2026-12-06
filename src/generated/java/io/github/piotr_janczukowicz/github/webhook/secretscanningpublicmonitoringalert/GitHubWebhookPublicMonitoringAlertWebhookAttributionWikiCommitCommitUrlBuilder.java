package io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookPublicMonitoringAlertWebhookAttributionWikiCommitCommitUrlBuilder {

    private String path;
    private int startLine;
    private int endLine;
    private int startColumn;
    private int endColumn;
    private String blobSha;
    private String pageUrl;
    private String commitSha;
    private String commitUrl;

    private GitHubWebhookPublicMonitoringAlertWebhookAttributionWikiCommitCommitUrlBuilder() {}

    public static GitHubWebhookPublicMonitoringAlertWebhookAttributionWikiCommitCommitUrlBuilder builder() {
        return new GitHubWebhookPublicMonitoringAlertWebhookAttributionWikiCommitCommitUrlBuilder();
    }

    public static GitHubWebhookPublicMonitoringAlertWebhookAttributionWikiCommitCommitUrlBuilder builder(final GitHubWebhookPublicMonitoringAlertWebhookAttributionWikiCommitCommitUrl from) {
        return new GitHubWebhookPublicMonitoringAlertWebhookAttributionWikiCommitCommitUrlBuilder()
                .path(from.path())
                .startLine(from.startLine())
                .endLine(from.endLine())
                .startColumn(from.startColumn())
                .endColumn(from.endColumn())
                .blobSha(from.blobSha())
                .pageUrl(from.pageUrl())
                .commitSha(from.commitSha())
                .commitUrl(from.commitUrl());
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionWikiCommitCommitUrlBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionWikiCommitCommitUrlBuilder startLine(final int startLine) {
        this.startLine = startLine;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionWikiCommitCommitUrlBuilder endLine(final int endLine) {
        this.endLine = endLine;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionWikiCommitCommitUrlBuilder startColumn(final int startColumn) {
        this.startColumn = startColumn;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionWikiCommitCommitUrlBuilder endColumn(final int endColumn) {
        this.endColumn = endColumn;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionWikiCommitCommitUrlBuilder blobSha(final String blobSha) {
        this.blobSha = blobSha;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionWikiCommitCommitUrlBuilder pageUrl(final String pageUrl) {
        this.pageUrl = pageUrl;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionWikiCommitCommitUrlBuilder commitSha(final String commitSha) {
        this.commitSha = commitSha;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionWikiCommitCommitUrlBuilder commitUrl(final String commitUrl) {
        this.commitUrl = commitUrl;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionWikiCommitCommitUrl build() {
        return new GitHubWebhookPublicMonitoringAlertWebhookAttributionWikiCommitCommitUrl(path, startLine, endLine, startColumn, endColumn, blobSha, pageUrl, commitSha, commitUrl);
    }
}
