package io.github.piotr_janczukowicz.github.webhook.deployment;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookDeploymentEvent extends GitHubWebhookEvent
        permits GitHubWebhookDeploymentCreatedEvent, GitHubWebhookDeploymentUnknownActionEvent {}
