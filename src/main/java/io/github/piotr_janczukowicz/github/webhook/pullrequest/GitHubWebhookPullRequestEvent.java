package io.github.piotr_janczukowicz.github.webhook.pullrequest;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookPullRequestEvent extends GitHubWebhookEvent
        permits GitHubWebhookPullRequestAssignedEvent,
                GitHubWebhookPullRequestAutoMergeDisabledEvent,
                GitHubWebhookPullRequestAutoMergeEnabledEvent,
                GitHubWebhookPullRequestClosedEvent,
                GitHubWebhookPullRequestConvertedToDraftEvent,
                GitHubWebhookPullRequestDemilestonedEvent,
                GitHubWebhookPullRequestDequeuedEvent,
                GitHubWebhookPullRequestEditedEvent,
                GitHubWebhookPullRequestEnqueuedEvent,
                GitHubWebhookPullRequestLabeledEvent,
                GitHubWebhookPullRequestLockedEvent,
                GitHubWebhookPullRequestMilestonedEvent,
                GitHubWebhookPullRequestOpenedEvent,
                GitHubWebhookPullRequestReadyForReviewEvent,
                GitHubWebhookPullRequestReopenedEvent,
                GitHubWebhookPullRequestReviewRequestRemovedEvent,
                GitHubWebhookPullRequestReviewRequestedEvent,
                GitHubWebhookPullRequestStackedEvent,
                GitHubWebhookPullRequestSynchronizeEvent,
                GitHubWebhookPullRequestUnassignedEvent,
                GitHubWebhookPullRequestUnlabeledEvent,
                GitHubWebhookPullRequestUnlockedEvent,
                GitHubWebhookPullRequestUnknownActionEvent {}
