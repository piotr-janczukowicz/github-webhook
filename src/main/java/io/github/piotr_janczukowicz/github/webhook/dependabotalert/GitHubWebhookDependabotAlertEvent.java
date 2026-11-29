package io.github.piotr_janczukowicz.github.webhook.dependabotalert;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookDependabotAlertEvent extends GitHubWebhookEvent
        permits GitHubWebhookDependabotAlertAssigneesChangedEvent,
                GitHubWebhookDependabotAlertAutoDismissedEvent,
                GitHubWebhookDependabotAlertAutoReopenedEvent,
                GitHubWebhookDependabotAlertCreatedEvent,
                GitHubWebhookDependabotAlertDismissedEvent,
                GitHubWebhookDependabotAlertFixedEvent,
                GitHubWebhookDependabotAlertReintroducedEvent,
                GitHubWebhookDependabotAlertReopenedEvent,
                GitHubWebhookDependabotAlertWithdrawnEvent,
                GitHubWebhookDependabotAlertUnknownActionEvent {}
