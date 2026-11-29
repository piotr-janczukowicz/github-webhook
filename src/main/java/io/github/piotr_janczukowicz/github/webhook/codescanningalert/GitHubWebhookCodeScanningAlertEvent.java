package io.github.piotr_janczukowicz.github.webhook.codescanningalert;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookCodeScanningAlertEvent extends GitHubWebhookEvent
        permits GitHubWebhookCodeScanningAlertAppearedInBranchEvent,
                GitHubWebhookCodeScanningAlertClosedByUserEvent,
                GitHubWebhookCodeScanningAlertCreatedEvent,
                GitHubWebhookCodeScanningAlertFixedEvent,
                GitHubWebhookCodeScanningAlertReopenedByUserEvent,
                GitHubWebhookCodeScanningAlertReopenedEvent,
                GitHubWebhookCodeScanningAlertUpdatedAssignmentEvent,
                GitHubWebhookCodeScanningAlertUnknownActionEvent {}
