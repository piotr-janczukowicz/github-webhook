package io.github.piotr_janczukowicz.github.webhook.installationtarget;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookInstallationTargetEvent extends GitHubWebhookEvent
        permits GitHubWebhookInstallationTargetRenamedEvent, GitHubWebhookInstallationTargetUnknownActionEvent {}
