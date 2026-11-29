package io.github.piotr_janczukowicz.github.webhook.installationrepositories;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookInstallationRepositoriesEvent extends GitHubWebhookEvent
        permits GitHubWebhookInstallationRepositoriesAddedEvent,
                GitHubWebhookInstallationRepositoriesRemovedEvent,
                GitHubWebhookInstallationRepositoriesUnknownActionEvent {}
