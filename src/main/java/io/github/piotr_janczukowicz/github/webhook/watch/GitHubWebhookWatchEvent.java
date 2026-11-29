package io.github.piotr_janczukowicz.github.webhook.watch;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookWatchEvent extends GitHubWebhookEvent
        permits GitHubWebhookWatchStartedEvent, GitHubWebhookWatchUnknownActionEvent {}
