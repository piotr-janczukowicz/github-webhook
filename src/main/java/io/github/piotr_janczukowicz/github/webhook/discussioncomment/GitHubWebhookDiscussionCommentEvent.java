package io.github.piotr_janczukowicz.github.webhook.discussioncomment;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookDiscussionCommentEvent extends GitHubWebhookEvent
        permits GitHubWebhookDiscussionCommentCreatedEvent,
                GitHubWebhookDiscussionCommentDeletedEvent,
                GitHubWebhookDiscussionCommentEditedEvent,
                GitHubWebhookDiscussionCommentUnknownActionEvent {}
