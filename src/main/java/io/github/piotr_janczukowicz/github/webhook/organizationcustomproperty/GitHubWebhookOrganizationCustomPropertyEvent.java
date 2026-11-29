package io.github.piotr_janczukowicz.github.webhook.organizationcustomproperty;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookOrganizationCustomPropertyEvent extends GitHubWebhookEvent
        permits GitHubWebhookOrganizationCustomPropertyCreatedEvent,
                GitHubWebhookOrganizationCustomPropertyDeletedEvent,
                GitHubWebhookOrganizationCustomPropertyUpdatedEvent,
                GitHubWebhookOrganizationCustomPropertyUnknownActionEvent {}
