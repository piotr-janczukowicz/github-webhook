package io.github.piotr_janczukowicz.github.webhook.dismissalrequestcodescanning;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookDismissalRequestCodeScanningEvent extends GitHubWebhookEvent
        permits GitHubWebhookDismissalRequestCodeScanningCreatedEvent,
                GitHubWebhookDismissalRequestCodeScanningResponseSubmittedEvent,
                GitHubWebhookDismissalRequestCodeScanningUnknownActionEvent {}
