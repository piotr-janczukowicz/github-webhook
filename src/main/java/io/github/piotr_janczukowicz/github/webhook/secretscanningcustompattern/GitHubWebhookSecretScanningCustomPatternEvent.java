package io.github.piotr_janczukowicz.github.webhook.secretscanningcustompattern;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookSecretScanningCustomPatternEvent extends GitHubWebhookEvent
        permits GitHubWebhookSecretScanningCustomPatternBulkDryRunCompletedEvent,
                GitHubWebhookSecretScanningCustomPatternUnknownEvent {}
