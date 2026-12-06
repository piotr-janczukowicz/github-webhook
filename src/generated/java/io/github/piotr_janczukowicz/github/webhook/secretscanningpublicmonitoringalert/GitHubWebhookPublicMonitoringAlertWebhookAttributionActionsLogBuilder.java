package io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookPublicMonitoringAlertWebhookAttributionActionsLogBuilder {

    private String path;
    private Integer startLine;
    private Integer endLine;
    private Integer startColumn;
    private Integer endColumn;
    private String blobSha;
    private String commitSha;
    private String htmlUrl;
    private Integer contentNumber;
    private Long contentId;

    private GitHubWebhookPublicMonitoringAlertWebhookAttributionActionsLogBuilder() {}

    public static GitHubWebhookPublicMonitoringAlertWebhookAttributionActionsLogBuilder builder() {
        return new GitHubWebhookPublicMonitoringAlertWebhookAttributionActionsLogBuilder();
    }

    public static GitHubWebhookPublicMonitoringAlertWebhookAttributionActionsLogBuilder builder(final GitHubWebhookPublicMonitoringAlertWebhookAttributionActionsLog from) {
        return new GitHubWebhookPublicMonitoringAlertWebhookAttributionActionsLogBuilder()
                .path(from.path())
                .startLine(from.startLine())
                .endLine(from.endLine())
                .startColumn(from.startColumn())
                .endColumn(from.endColumn())
                .blobSha(from.blobSha())
                .commitSha(from.commitSha())
                .htmlUrl(from.htmlUrl())
                .contentNumber(from.contentNumber())
                .contentId(from.contentId());
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionActionsLogBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionActionsLogBuilder startLine(final Integer startLine) {
        this.startLine = startLine;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionActionsLogBuilder endLine(final Integer endLine) {
        this.endLine = endLine;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionActionsLogBuilder startColumn(final Integer startColumn) {
        this.startColumn = startColumn;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionActionsLogBuilder endColumn(final Integer endColumn) {
        this.endColumn = endColumn;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionActionsLogBuilder blobSha(final String blobSha) {
        this.blobSha = blobSha;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionActionsLogBuilder commitSha(final String commitSha) {
        this.commitSha = commitSha;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionActionsLogBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionActionsLogBuilder contentNumber(final Integer contentNumber) {
        this.contentNumber = contentNumber;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionActionsLogBuilder contentId(final Long contentId) {
        this.contentId = contentId;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionActionsLog build() {
        return new GitHubWebhookPublicMonitoringAlertWebhookAttributionActionsLog(path, startLine, endLine, startColumn, endColumn, blobSha, commitSha, htmlUrl, contentNumber, contentId);
    }
}
