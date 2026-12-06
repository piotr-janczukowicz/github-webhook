package io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueCommentIssueCommentUrlBuilder {

    private String issueCommentUrl;
    private String htmlUrl;

    private GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueCommentIssueCommentUrlBuilder() {}

    public static GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueCommentIssueCommentUrlBuilder builder() {
        return new GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueCommentIssueCommentUrlBuilder();
    }

    public static GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueCommentIssueCommentUrlBuilder builder(final GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueCommentIssueCommentUrl from) {
        return new GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueCommentIssueCommentUrlBuilder()
                .issueCommentUrl(from.issueCommentUrl())
                .htmlUrl(from.htmlUrl());
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueCommentIssueCommentUrlBuilder issueCommentUrl(final String issueCommentUrl) {
        this.issueCommentUrl = issueCommentUrl;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueCommentIssueCommentUrlBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueCommentIssueCommentUrl build() {
        return new GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueCommentIssueCommentUrl(issueCommentUrl, htmlUrl);
    }
}
