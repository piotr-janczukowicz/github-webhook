package io.github.piotr_janczukowicz.github.webhook.codescanninganalysis;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookCodeScanningAnalysisEvent extends GitHubWebhookEvent
        permits GitHubWebhookCodeScanningAnalysisCompletedEvent, GitHubWebhookCodeScanningAnalysisUnknownEvent {}
