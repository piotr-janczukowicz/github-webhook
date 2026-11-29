package io.github.piotr_janczukowicz.github.webhook.discussion;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookDiscussionEvent extends GitHubWebhookEvent
        permits GitHubWebhookDiscussionAnsweredEvent,
                GitHubWebhookDiscussionCategoryChangedEvent,
                GitHubWebhookDiscussionClosedEvent,
                GitHubWebhookDiscussionCreatedEvent,
                GitHubWebhookDiscussionDeletedEvent,
                GitHubWebhookDiscussionEditedEvent,
                GitHubWebhookDiscussionLabeledEvent,
                GitHubWebhookDiscussionLockedEvent,
                GitHubWebhookDiscussionPinnedEvent,
                GitHubWebhookDiscussionReopenedEvent,
                GitHubWebhookDiscussionTransferredEvent,
                GitHubWebhookDiscussionUnansweredEvent,
                GitHubWebhookDiscussionUnlabeledEvent,
                GitHubWebhookDiscussionUnlockedEvent,
                GitHubWebhookDiscussionUnpinnedEvent,
                GitHubWebhookDiscussionUnknownActionEvent {}
