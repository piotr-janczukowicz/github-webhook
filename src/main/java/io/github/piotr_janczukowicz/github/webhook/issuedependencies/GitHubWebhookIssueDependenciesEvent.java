package io.github.piotr_janczukowicz.github.webhook.issuedependencies;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookIssueDependenciesEvent extends GitHubWebhookEvent
        permits GitHubWebhookIssueDependenciesBlockedByAddedEvent,
                GitHubWebhookIssueDependenciesBlockedByRemovedEvent,
                GitHubWebhookIssueDependenciesBlockingAddedEvent,
                GitHubWebhookIssueDependenciesBlockingRemovedEvent,
                GitHubWebhookIssueDependenciesUnknownActionEvent {}
