package io.github.piotr_janczukowicz.github.webhook.orgblock;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookOrgBlockEvent extends GitHubWebhookEvent
        permits GitHubWebhookOrgBlockBlockedEvent,
                GitHubWebhookOrgBlockUnblockedEvent,
                GitHubWebhookOrgBlockUnknownActionEvent {}
