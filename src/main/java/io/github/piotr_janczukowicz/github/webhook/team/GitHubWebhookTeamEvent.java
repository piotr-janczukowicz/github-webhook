package io.github.piotr_janczukowicz.github.webhook.team;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookTeamEvent extends GitHubWebhookEvent
        permits GitHubWebhookTeamAddedToRepositoryEvent,
                GitHubWebhookTeamCreatedEvent,
                GitHubWebhookTeamDeletedEvent,
                GitHubWebhookTeamEditedEvent,
                GitHubWebhookTeamRemovedFromRepositoryEvent,
                GitHubWebhookTeamUnknownActionEvent {}
