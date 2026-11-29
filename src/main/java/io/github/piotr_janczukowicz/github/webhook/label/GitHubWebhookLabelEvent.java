package io.github.piotr_janczukowicz.github.webhook.label;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookLabelEvent extends GitHubWebhookEvent
        permits GitHubWebhookLabelArchivedEvent,
                GitHubWebhookLabelCreatedEvent,
                GitHubWebhookLabelDeletedEvent,
                GitHubWebhookLabelEditedEvent,
                GitHubWebhookLabelUnarchivedEvent,
                GitHubWebhookLabelUnknownActionEvent {}
