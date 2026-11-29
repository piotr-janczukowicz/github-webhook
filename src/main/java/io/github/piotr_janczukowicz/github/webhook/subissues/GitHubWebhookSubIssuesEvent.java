package io.github.piotr_janczukowicz.github.webhook.subissues;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookSubIssuesEvent extends GitHubWebhookEvent
        permits GitHubWebhookSubIssuesParentIssueAddedEvent,
                GitHubWebhookSubIssuesParentIssueRemovedEvent,
                GitHubWebhookSubIssuesSubIssueAddedEvent,
                GitHubWebhookSubIssuesSubIssueRemovedEvent,
                GitHubWebhookSubIssuesUnknownActionEvent {}
