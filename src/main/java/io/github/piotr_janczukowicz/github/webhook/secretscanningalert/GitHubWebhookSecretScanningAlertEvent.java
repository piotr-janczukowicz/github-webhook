package io.github.piotr_janczukowicz.github.webhook.secretscanningalert;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookSecretScanningAlertEvent extends GitHubWebhookEvent
        permits GitHubWebhookSecretScanningAlertAssignedEvent,
                GitHubWebhookSecretScanningAlertCreatedEvent,
                GitHubWebhookSecretScanningAlertMetadataCreatedEvent,
                GitHubWebhookSecretScanningAlertMetadataRemovedEvent,
                GitHubWebhookSecretScanningAlertPubliclyLeakedEvent,
                GitHubWebhookSecretScanningAlertReopenedEvent,
                GitHubWebhookSecretScanningAlertResolvedEvent,
                GitHubWebhookSecretScanningAlertUnassignedEvent,
                GitHubWebhookSecretScanningAlertValidatedEvent,
                GitHubWebhookSecretScanningAlertUnknownActionEvent {}
