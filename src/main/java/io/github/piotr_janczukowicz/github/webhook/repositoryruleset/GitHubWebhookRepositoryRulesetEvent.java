package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookRepositoryRulesetEvent extends GitHubWebhookEvent
        permits GitHubWebhookRepositoryRulesetCreatedEvent,
                GitHubWebhookRepositoryRulesetDeletedEvent,
                GitHubWebhookRepositoryRulesetEditedEvent,
                GitHubWebhookRepositoryRulesetUnknownActionEvent {}
