package io.github.piotr_janczukowicz.github.webhook.workflowrun;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookWorkflowRunEvent extends GitHubWebhookEvent
        permits GitHubWebhookWorkflowRunCompletedEvent,
                GitHubWebhookWorkflowRunInProgressEvent,
                GitHubWebhookWorkflowRunRequestedEvent,
                GitHubWebhookWorkflowRunUnknownActionEvent {}
