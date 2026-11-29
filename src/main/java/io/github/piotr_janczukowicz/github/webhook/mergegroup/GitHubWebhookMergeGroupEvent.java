package io.github.piotr_janczukowicz.github.webhook.mergegroup;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookMergeGroupEvent extends GitHubWebhookEvent
        permits GitHubWebhookMergeGroupChecksRequestedEvent,
                GitHubWebhookMergeGroupDestroyedEvent,
                GitHubWebhookMergeGroupUnknownActionEvent {}
