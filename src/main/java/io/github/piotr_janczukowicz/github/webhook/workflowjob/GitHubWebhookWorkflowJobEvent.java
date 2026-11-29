package io.github.piotr_janczukowicz.github.webhook.workflowjob;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookWorkflowJobEvent extends GitHubWebhookEvent
        permits GitHubWebhookWorkflowJobCompletedEvent,
                GitHubWebhookWorkflowJobInProgressEvent,
                GitHubWebhookWorkflowJobQueuedEvent,
                GitHubWebhookWorkflowJobWaitingEvent,
                GitHubWebhookWorkflowJobUnknownActionEvent {}
