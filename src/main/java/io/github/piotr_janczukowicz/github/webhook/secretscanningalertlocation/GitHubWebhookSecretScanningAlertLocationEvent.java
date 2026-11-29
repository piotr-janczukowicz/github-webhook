package io.github.piotr_janczukowicz.github.webhook.secretscanningalertlocation;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookSecretScanningAlertLocationEvent extends GitHubWebhookEvent
        permits GitHubWebhookSecretScanningAlertLocationCreatedEvent,
                GitHubWebhookSecretScanningAlertLocationUnknownActionEvent {}
