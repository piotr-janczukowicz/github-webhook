package io.github.piotr_janczukowicz.github.webhook.member;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookMemberEvent extends GitHubWebhookEvent
        permits GitHubWebhookMemberAddedEvent,
                GitHubWebhookMemberEditedEvent,
                GitHubWebhookMemberRemovedEvent,
                GitHubWebhookMemberUnknownActionEvent {}
