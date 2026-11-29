package io.github.piotr_janczukowicz.github.webhook.meta;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookMetaEvent extends GitHubWebhookEvent
        permits GitHubWebhookMetaDeletedEvent, GitHubWebhookMetaUnknownActionEvent {}
