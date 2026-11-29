package io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonSubTypes({
    @JsonSubTypes.Type(GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueCommentIssueCommentUrl.class),
    @JsonSubTypes.Type(GitHubWebhookPublicMonitoringAlertWebhookAttributionActionsLog.class)
})
@JsonTypeInfo(
        use = JsonTypeInfo.Id.DEDUCTION,
        defaultImpl = GitHubWebhookPublicMonitoringAlertWebhookAttributionActionsLog.class)
public sealed interface GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueComment
        permits GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueCommentIssueCommentUrl,
                GitHubWebhookPublicMonitoringAlertWebhookAttributionActionsLog {}
