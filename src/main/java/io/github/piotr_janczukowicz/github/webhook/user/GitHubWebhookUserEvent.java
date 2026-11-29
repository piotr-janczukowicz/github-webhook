package io.github.piotr_janczukowicz.github.webhook.user;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookUserEvent extends GitHubWebhookEvent
        permits GitHubWebhookUserCreatedEvent, GitHubWebhookUserDeletedEvent, GitHubWebhookUserUnknownActionEvent {}
