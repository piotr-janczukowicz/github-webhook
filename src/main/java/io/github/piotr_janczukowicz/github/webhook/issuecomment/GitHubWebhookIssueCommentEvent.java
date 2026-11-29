package io.github.piotr_janczukowicz.github.webhook.issuecomment;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookIssueCommentEvent extends GitHubWebhookEvent
        permits GitHubWebhookIssueCommentCreatedEvent,
                GitHubWebhookIssueCommentDeletedEvent,
                GitHubWebhookIssueCommentEditedEvent,
                GitHubWebhookIssueCommentPinnedEvent,
                GitHubWebhookIssueCommentUnpinnedEvent,
                GitHubWebhookIssueCommentUnknownActionEvent {}
