package io.github.piotr_janczukowicz.github.webhook.enterprise;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookEnterpriseEvent extends GitHubWebhookEvent
        permits GitHubWebhookEnterpriseAnonymousAccessDisabledEvent,
                GitHubWebhookEnterpriseAnonymousAccessEnabledEvent,
                GitHubWebhookEnterpriseUnknownActionEvent {}
