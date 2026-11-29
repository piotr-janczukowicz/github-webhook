package io.github.piotr_janczukowicz.github.webhook.deploykey;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookDeployKeyEvent extends GitHubWebhookEvent
        permits GitHubWebhookDeployKeyCreatedEvent,
                GitHubWebhookDeployKeyDeletedEvent,
                GitHubWebhookDeployKeyUnknownActionEvent {}
