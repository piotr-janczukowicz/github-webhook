package io.github.piotr_janczukowicz.github.webhook.bypassrequestsecretscanning;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookBypassRequestSecretScanningEvent extends GitHubWebhookEvent
        permits GitHubWebhookBypassRequestSecretScanningCancelledEvent,
                GitHubWebhookBypassRequestSecretScanningCompletedEvent,
                GitHubWebhookBypassRequestSecretScanningCreatedEvent,
                GitHubWebhookBypassRequestSecretScanningResponseDismissedEvent,
                GitHubWebhookBypassRequestSecretScanningResponseSubmittedEvent,
                GitHubWebhookBypassRequestSecretScanningUnknownActionEvent {}
