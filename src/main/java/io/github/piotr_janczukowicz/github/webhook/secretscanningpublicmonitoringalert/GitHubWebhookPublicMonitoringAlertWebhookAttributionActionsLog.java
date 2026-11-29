package io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.Flavors;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@Flavors({GitHubWebhookFlavor.GHEC})
@RecordBuilder
public record GitHubWebhookPublicMonitoringAlertWebhookAttributionActionsLog(
        @Nullable String path,
        @Nullable Integer startLine,
        @Nullable Integer endLine,
        @Nullable Integer startColumn,
        @Nullable Integer endColumn,
        @Nullable String blobSha,
        @Nullable String commitSha,
        @Nullable String htmlUrl,
        @Nullable Integer contentNumber,
        @Nullable Long contentId)
        implements GitHubWebhookPublicMonitoringAlertWebhookAttributionCommit,
                GitHubWebhookPublicMonitoringAlertWebhookAttributionDiscussionBody,
                GitHubWebhookPublicMonitoringAlertWebhookAttributionDiscussionComment,
                GitHubWebhookPublicMonitoringAlertWebhookAttributionDiscussionTitle,
                GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueBody,
                GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueComment,
                GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueTitle,
                GitHubWebhookPublicMonitoringAlertWebhookAttributionPullRequestBody,
                GitHubWebhookPublicMonitoringAlertWebhookAttributionPullRequestComment,
                GitHubWebhookPublicMonitoringAlertWebhookAttributionPullRequestReview,
                GitHubWebhookPublicMonitoringAlertWebhookAttributionPullRequestReviewComment,
                GitHubWebhookPublicMonitoringAlertWebhookAttributionPullRequestTitle,
                GitHubWebhookPublicMonitoringAlertWebhookAttributionWikiCommit {}
