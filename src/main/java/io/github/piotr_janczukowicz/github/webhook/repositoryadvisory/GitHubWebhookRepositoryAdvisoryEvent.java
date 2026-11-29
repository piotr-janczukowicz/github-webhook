package io.github.piotr_janczukowicz.github.webhook.repositoryadvisory;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookRepositoryAdvisoryEvent extends GitHubWebhookEvent
        permits GitHubWebhookRepositoryAdvisoryPublishedEvent,
                GitHubWebhookRepositoryAdvisoryReportedEvent,
                GitHubWebhookRepositoryAdvisoryUnknownActionEvent {}
