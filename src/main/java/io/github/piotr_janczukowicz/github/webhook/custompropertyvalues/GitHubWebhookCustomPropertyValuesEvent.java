package io.github.piotr_janczukowicz.github.webhook.custompropertyvalues;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookCustomPropertyValuesEvent extends GitHubWebhookEvent
        permits GitHubWebhookCustomPropertyValuesUpdatedEvent, GitHubWebhookCustomPropertyValuesUnknownActionEvent {}
