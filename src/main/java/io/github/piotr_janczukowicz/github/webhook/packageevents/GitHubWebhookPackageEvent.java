package io.github.piotr_janczukowicz.github.webhook.packageevents;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookPackageEvent extends GitHubWebhookEvent
        permits GitHubWebhookPackagePublishedEvent,
                GitHubWebhookPackageUpdatedEvent,
                GitHubWebhookPackageUnknownActionEvent {}
