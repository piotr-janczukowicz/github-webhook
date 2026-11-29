package io.github.piotr_janczukowicz.github.webhook.issues;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookIssuesEvent extends GitHubWebhookEvent
        permits GitHubWebhookIssuesAssignedEvent,
                GitHubWebhookIssuesClosedEvent,
                GitHubWebhookIssuesDeletedEvent,
                GitHubWebhookIssuesDemilestonedEvent,
                GitHubWebhookIssuesEditedEvent,
                GitHubWebhookIssuesFieldAddedEvent,
                GitHubWebhookIssuesFieldRemovedEvent,
                GitHubWebhookIssuesLabeledEvent,
                GitHubWebhookIssuesLockedEvent,
                GitHubWebhookIssuesMilestonedEvent,
                GitHubWebhookIssuesOpenedEvent,
                GitHubWebhookIssuesPinnedEvent,
                GitHubWebhookIssuesReopenedEvent,
                GitHubWebhookIssuesStatusChangedEvent,
                GitHubWebhookIssuesTransferredEvent,
                GitHubWebhookIssuesTypedEvent,
                GitHubWebhookIssuesUnassignedEvent,
                GitHubWebhookIssuesUnlabeledEvent,
                GitHubWebhookIssuesUnlockedEvent,
                GitHubWebhookIssuesUnpinnedEvent,
                GitHubWebhookIssuesUntypedEvent,
                GitHubWebhookIssuesUnknownActionEvent {}
