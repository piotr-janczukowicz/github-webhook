package io.github.piotr_janczukowicz.github.webhook.organizationcustompropertyvalues;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookOrganizationCustomPropertyValuesEvent extends GitHubWebhookEvent
        permits GitHubWebhookOrganizationCustomPropertyValuesUpdatedEvent,
                GitHubWebhookOrganizationCustomPropertyValuesUnknownActionEvent {}
