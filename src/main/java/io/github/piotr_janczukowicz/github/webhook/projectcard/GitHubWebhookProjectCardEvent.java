package io.github.piotr_janczukowicz.github.webhook.projectcard;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookProjectCardEvent extends GitHubWebhookEvent
        permits GitHubWebhookProjectCardConvertedEvent,
                GitHubWebhookProjectCardCreatedEvent,
                GitHubWebhookProjectCardDeletedEvent,
                GitHubWebhookProjectCardEditedEvent,
                GitHubWebhookProjectCardMovedEvent,
                GitHubWebhookProjectCardUnknownActionEvent {}
