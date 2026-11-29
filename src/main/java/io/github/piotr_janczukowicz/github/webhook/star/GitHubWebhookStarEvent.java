package io.github.piotr_janczukowicz.github.webhook.star;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookStarEvent extends GitHubWebhookEvent
        permits GitHubWebhookStarCreatedEvent, GitHubWebhookStarDeletedEvent, GitHubWebhookStarUnknownActionEvent {}
