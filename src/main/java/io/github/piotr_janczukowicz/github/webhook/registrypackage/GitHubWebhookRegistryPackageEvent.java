package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookRegistryPackageEvent extends GitHubWebhookEvent
        permits GitHubWebhookRegistryPackagePublishedEvent,
                GitHubWebhookRegistryPackageUpdatedEvent,
                GitHubWebhookRegistryPackageUnknownActionEvent {}
