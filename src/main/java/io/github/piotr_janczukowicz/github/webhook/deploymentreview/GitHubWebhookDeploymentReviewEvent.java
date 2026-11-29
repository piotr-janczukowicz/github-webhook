package io.github.piotr_janczukowicz.github.webhook.deploymentreview;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookDeploymentReviewEvent extends GitHubWebhookEvent
        permits GitHubWebhookDeploymentReviewApprovedEvent,
                GitHubWebhookDeploymentReviewRejectedEvent,
                GitHubWebhookDeploymentReviewRequestedEvent,
                GitHubWebhookDeploymentReviewUnknownActionEvent {}
