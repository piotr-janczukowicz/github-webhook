package io.github.piotr_janczukowicz.github.webhook.dismissalrequestdependabot;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookDismissalRequestDependabotEvent extends GitHubWebhookEvent
        permits GitHubWebhookDismissalRequestDependabotCancelledEvent,
                GitHubWebhookDismissalRequestDependabotCreatedEvent,
                GitHubWebhookDismissalRequestDependabotResponseSubmittedEvent,
                GitHubWebhookDismissalRequestDependabotUnknownActionEvent {}
