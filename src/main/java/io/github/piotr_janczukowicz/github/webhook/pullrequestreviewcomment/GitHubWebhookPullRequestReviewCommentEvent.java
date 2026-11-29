package io.github.piotr_janczukowicz.github.webhook.pullrequestreviewcomment;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookPullRequestReviewCommentEvent extends GitHubWebhookEvent
        permits GitHubWebhookPullRequestReviewCommentCreatedEvent,
                GitHubWebhookPullRequestReviewCommentDeletedEvent,
                GitHubWebhookPullRequestReviewCommentEditedEvent,
                GitHubWebhookPullRequestReviewCommentUnknownActionEvent {}
