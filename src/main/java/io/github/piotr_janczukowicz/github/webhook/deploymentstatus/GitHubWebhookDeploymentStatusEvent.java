package io.github.piotr_janczukowicz.github.webhook.deploymentstatus;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookDeploymentStatusEvent extends GitHubWebhookEvent
        permits GitHubWebhookDeploymentStatusCreatedEvent, GitHubWebhookDeploymentStatusUnknownActionEvent {}
