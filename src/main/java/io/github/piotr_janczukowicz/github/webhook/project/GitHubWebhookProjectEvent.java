package io.github.piotr_janczukowicz.github.webhook.project;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookProjectEvent extends GitHubWebhookEvent
        permits GitHubWebhookProjectClosedEvent,
                GitHubWebhookProjectCreatedEvent,
                GitHubWebhookProjectDeletedEvent,
                GitHubWebhookProjectEditedEvent,
                GitHubWebhookProjectReopenedEvent,
                GitHubWebhookProjectUnknownActionEvent {}
