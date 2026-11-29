package io.github.piotr_janczukowicz.github.webhook.dismissalrequestlicensecompliance;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookDismissalRequestLicenseComplianceEvent extends GitHubWebhookEvent
        permits GitHubWebhookDismissalRequestLicenseComplianceCancelledEvent,
                GitHubWebhookDismissalRequestLicenseComplianceCreatedEvent,
                GitHubWebhookDismissalRequestLicenseComplianceResponseSubmittedEvent,
                GitHubWebhookDismissalRequestLicenseComplianceUnknownActionEvent {}
