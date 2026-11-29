package io.github.piotr_janczukowicz.github.webhook.checksuite;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookCheckSuiteEvent extends GitHubWebhookEvent
        permits GitHubWebhookCheckSuiteCompletedEvent,
                GitHubWebhookCheckSuiteRequestedEvent,
                GitHubWebhookCheckSuiteRerequestedEvent,
                GitHubWebhookCheckSuiteUnknownActionEvent {}
