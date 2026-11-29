package io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookSecretScanningPublicMonitoringAlertEvent extends GitHubWebhookEvent
        permits GitHubWebhookSecretScanningPublicMonitoringAlertCreatedEvent,
                GitHubWebhookSecretScanningPublicMonitoringAlertDismissedEvent,
                GitHubWebhookSecretScanningPublicMonitoringAlertReopenedEvent,
                GitHubWebhookSecretScanningPublicMonitoringAlertValidatedEvent,
                GitHubWebhookSecretScanningPublicMonitoringAlertUnknownActionEvent {}
