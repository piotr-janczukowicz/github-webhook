package io.github.piotr_janczukowicz.github.webhook.package_;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookPackageEvent extends GitHubWebhookEvent
        permits GitHubWebhookPackagePublishedEvent,
                GitHubWebhookPackageUpdatedEvent,
                GitHubWebhookPackageUnknownEvent {}
