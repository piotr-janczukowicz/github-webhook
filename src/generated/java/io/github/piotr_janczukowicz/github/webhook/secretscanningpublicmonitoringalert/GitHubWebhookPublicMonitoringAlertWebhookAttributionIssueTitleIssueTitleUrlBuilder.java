package io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueTitleIssueTitleUrlBuilder {

    private String issueTitleUrl;
    private String htmlUrl;

    private GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueTitleIssueTitleUrlBuilder() {}

    public static GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueTitleIssueTitleUrlBuilder builder() {
        return new GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueTitleIssueTitleUrlBuilder();
    }

    public static GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueTitleIssueTitleUrlBuilder builder(final GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueTitleIssueTitleUrl from) {
        return new GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueTitleIssueTitleUrlBuilder()
                .issueTitleUrl(from.issueTitleUrl())
                .htmlUrl(from.htmlUrl());
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueTitleIssueTitleUrlBuilder issueTitleUrl(final String issueTitleUrl) {
        this.issueTitleUrl = issueTitleUrl;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueTitleIssueTitleUrlBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueTitleIssueTitleUrl build() {
        return new GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueTitleIssueTitleUrl(issueTitleUrl, htmlUrl);
    }
}
