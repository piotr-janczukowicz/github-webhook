package io.github.piotr_janczukowicz.github.webhook.projectcolumn;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookProjectColumnEvent extends GitHubWebhookEvent
        permits GitHubWebhookProjectColumnCreatedEvent,
                GitHubWebhookProjectColumnDeletedEvent,
                GitHubWebhookProjectColumnEditedEvent,
                GitHubWebhookProjectColumnMovedEvent,
                GitHubWebhookProjectColumnUnknownActionEvent {}
