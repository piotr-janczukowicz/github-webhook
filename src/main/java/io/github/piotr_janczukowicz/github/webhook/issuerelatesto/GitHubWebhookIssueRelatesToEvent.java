package io.github.piotr_janczukowicz.github.webhook.issuerelatesto;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookIssueRelatesToEvent extends GitHubWebhookEvent
        permits GitHubWebhookIssueRelatesToRelatesToAddedEvent,
                GitHubWebhookIssueRelatesToRelatesToRemovedEvent,
                GitHubWebhookIssueRelatesToUnknownActionEvent {}
