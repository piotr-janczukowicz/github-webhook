package io.github.piotr_janczukowicz.github.webhook.release;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookReleaseEvent extends GitHubWebhookEvent
        permits GitHubWebhookReleaseCreatedEvent,
                GitHubWebhookReleaseDeletedEvent,
                GitHubWebhookReleaseEditedEvent,
                GitHubWebhookReleasePrereleasedEvent,
                GitHubWebhookReleasePublishedEvent,
                GitHubWebhookReleaseReleasedEvent,
                GitHubWebhookReleaseUnpublishedEvent,
                GitHubWebhookReleaseUnknownActionEvent {}
