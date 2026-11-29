package io.github.piotr_janczukowicz.github.webhook.dismissalrequestsecretscanning;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookDismissalRequestSecretScanningEvent extends GitHubWebhookEvent
        permits GitHubWebhookDismissalRequestSecretScanningCancelledEvent,
                GitHubWebhookDismissalRequestSecretScanningCompletedEvent,
                GitHubWebhookDismissalRequestSecretScanningCreatedEvent,
                GitHubWebhookDismissalRequestSecretScanningResponseDismissedEvent,
                GitHubWebhookDismissalRequestSecretScanningResponseSubmittedEvent,
                GitHubWebhookDismissalRequestSecretScanningUnknownActionEvent {}
