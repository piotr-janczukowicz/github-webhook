package io.github.piotr_janczukowicz.github.webhook.secretscanningscan;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookSecretScanningScanEvent extends GitHubWebhookEvent
        permits GitHubWebhookSecretScanningScanCompletedEvent, GitHubWebhookSecretScanningScanUnknownActionEvent {}
