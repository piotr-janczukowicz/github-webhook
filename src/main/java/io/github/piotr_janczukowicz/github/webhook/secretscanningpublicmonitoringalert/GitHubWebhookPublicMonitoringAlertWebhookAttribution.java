package io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.Flavors;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubWebhookFlavor.GHEC})
@RecordBuilder
public record GitHubWebhookPublicMonitoringAlertWebhookAttribution(
        @Nullable GitHubWebhookPublicMonitoringAlertWebhookAttributionSecretAuthor secretAuthor,
        @Nullable String committerEmail,
        @Nullable GitHubWebhookPublicMonitoringAlertWebhookAttributionCommit commit,
        @Nullable GitHubWebhookPublicMonitoringAlertWebhookAttributionWikiCommit wikiCommit,
        @Nullable GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueTitle issueTitle,
        @Nullable GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueBody issueBody,
        @Nullable GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueComment issueComment,
        @Nullable GitHubWebhookPublicMonitoringAlertWebhookAttributionPullRequestTitle pullRequestTitle,
        @Nullable GitHubWebhookPublicMonitoringAlertWebhookAttributionPullRequestBody pullRequestBody,
        @Nullable GitHubWebhookPublicMonitoringAlertWebhookAttributionPullRequestComment pullRequestComment,
        @Nullable GitHubWebhookPublicMonitoringAlertWebhookAttributionPullRequestReviewComment pullRequestReviewComment,
        @Nullable GitHubWebhookPublicMonitoringAlertWebhookAttributionPullRequestReview pullRequestReview,
        @Nullable GitHubWebhookPublicMonitoringAlertWebhookAttributionActionsLog pullRequestTimelineComment,
        @Nullable GitHubWebhookPublicMonitoringAlertWebhookAttributionDiscussionTitle discussionTitle,
        @Nullable GitHubWebhookPublicMonitoringAlertWebhookAttributionDiscussionBody discussionBody,
        @Nullable GitHubWebhookPublicMonitoringAlertWebhookAttributionDiscussionComment discussionComment,
        @Nullable GitHubWebhookPublicMonitoringAlertWebhookAttributionActionsLog commitMetadata,
        @Nullable GitHubWebhookPublicMonitoringAlertWebhookAttributionActionsLog commitComment,
        @Nullable GitHubWebhookPublicMonitoringAlertWebhookAttributionActionsLog actionsLog,
        @Nullable GitHubWebhookPublicMonitoringAlertWebhookAttributionActionsLog gistBlob,
        @Nullable GitHubWebhookPublicMonitoringAlertWebhookAttributionMethod method) {}
