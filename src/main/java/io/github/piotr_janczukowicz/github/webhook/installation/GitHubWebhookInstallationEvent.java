package io.github.piotr_janczukowicz.github.webhook.installation;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookInstallationEvent extends GitHubWebhookEvent
        permits GitHubWebhookInstallationCreatedEvent,
                GitHubWebhookInstallationDeletedEvent,
                GitHubWebhookInstallationNewPermissionsAcceptedEvent,
                GitHubWebhookInstallationSuspendEvent,
                GitHubWebhookInstallationUnsuspendEvent,
                GitHubWebhookInstallationUnknownActionEvent {}
