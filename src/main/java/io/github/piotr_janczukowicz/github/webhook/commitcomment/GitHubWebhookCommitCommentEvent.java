package io.github.piotr_janczukowicz.github.webhook.commitcomment;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookCommitCommentEvent extends GitHubWebhookEvent
        permits GitHubWebhookCommitCommentCreatedEvent, GitHubWebhookCommitCommentUnknownActionEvent {}
