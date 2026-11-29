package io.github.piotr_janczukowicz.github.webhook.checkrun;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookCheckRunEvent extends GitHubWebhookEvent
        permits GitHubWebhookCheckRunCompletedEvent,
                GitHubWebhookCheckRunCreatedEvent,
                GitHubWebhookCheckRunRequestedActionEvent,
                GitHubWebhookCheckRunRerequestedEvent,
                GitHubWebhookCheckRunUnknownActionEvent {}
