package io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueBodyIssueBodyUrlBuilder {

    private String issueBodyUrl;
    private String htmlUrl;

    private GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueBodyIssueBodyUrlBuilder() {}

    public static GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueBodyIssueBodyUrlBuilder builder() {
        return new GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueBodyIssueBodyUrlBuilder();
    }

    public static GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueBodyIssueBodyUrlBuilder builder(final GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueBodyIssueBodyUrl from) {
        return new GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueBodyIssueBodyUrlBuilder()
                .issueBodyUrl(from.issueBodyUrl())
                .htmlUrl(from.htmlUrl());
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueBodyIssueBodyUrlBuilder issueBodyUrl(final String issueBodyUrl) {
        this.issueBodyUrl = issueBodyUrl;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueBodyIssueBodyUrlBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueBodyIssueBodyUrl build() {
        return new GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueBodyIssueBodyUrl(issueBodyUrl, htmlUrl);
    }
}
