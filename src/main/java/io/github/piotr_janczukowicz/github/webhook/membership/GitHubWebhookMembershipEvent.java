package io.github.piotr_janczukowicz.github.webhook.membership;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookMembershipEvent extends GitHubWebhookEvent
        permits GitHubWebhookMembershipAddedEvent,
                GitHubWebhookMembershipRemovedEvent,
                GitHubWebhookMembershipUnknownActionEvent {}
