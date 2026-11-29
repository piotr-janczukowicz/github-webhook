package io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonSubTypes({
    @JsonSubTypes.Type(GitHubWebhookWebhookAttributionDiscussionBodyDiscussionBodyUrl.class),
    @JsonSubTypes.Type(GitHubWebhookPublicMonitoringAlertWebhookAttributionActionsLog.class)
})
@JsonTypeInfo(
        use = JsonTypeInfo.Id.DEDUCTION,
        defaultImpl = GitHubWebhookPublicMonitoringAlertWebhookAttributionActionsLog.class)
public sealed interface GitHubWebhookPublicMonitoringAlertWebhookAttributionDiscussionBody
        permits GitHubWebhookWebhookAttributionDiscussionBodyDiscussionBodyUrl,
                GitHubWebhookPublicMonitoringAlertWebhookAttributionActionsLog {}
