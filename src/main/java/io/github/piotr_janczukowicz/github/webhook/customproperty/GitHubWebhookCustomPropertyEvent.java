package io.github.piotr_janczukowicz.github.webhook.customproperty;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookCustomPropertyEvent extends GitHubWebhookEvent
        permits GitHubWebhookCustomPropertyCreatedEvent,
                GitHubWebhookCustomPropertyDeletedEvent,
                GitHubWebhookCustomPropertyPromoteToEnterpriseEvent,
                GitHubWebhookCustomPropertyUpdatedEvent,
                GitHubWebhookCustomPropertyUnknownActionEvent {}
