package io.github.piotr_janczukowicz.github.webhook.repository;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookRepositoryEvent extends GitHubWebhookEvent
        permits GitHubWebhookRepositoryAnonymousAccessDisabledEvent,
                GitHubWebhookRepositoryAnonymousAccessEnabledEvent,
                GitHubWebhookRepositoryArchivedEvent,
                GitHubWebhookRepositoryCreatedEvent,
                GitHubWebhookRepositoryDeletedEvent,
                GitHubWebhookRepositoryEditedEvent,
                GitHubWebhookRepositoryPrivatizedEvent,
                GitHubWebhookRepositoryPublicizedEvent,
                GitHubWebhookRepositoryRenamedEvent,
                GitHubWebhookRepositoryTransferredEvent,
                GitHubWebhookRepositoryUnarchivedEvent,
                GitHubWebhookRepositoryUnknownActionEvent {}
