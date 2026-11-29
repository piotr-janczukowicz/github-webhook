package io.github.piotr_janczukowicz.github.webhook.securityadvisory;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookSecurityAdvisoryEvent extends GitHubWebhookEvent
        permits GitHubWebhookSecurityAdvisoryPublishedEvent,
                GitHubWebhookSecurityAdvisoryUpdatedEvent,
                GitHubWebhookSecurityAdvisoryWithdrawnEvent,
                GitHubWebhookSecurityAdvisoryUnknownActionEvent {}
