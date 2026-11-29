package io.github.piotr_janczukowicz.github.webhook.pullrequestreview;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookPullRequestReviewEvent extends GitHubWebhookEvent
        permits GitHubWebhookPullRequestReviewDismissedEvent,
                GitHubWebhookPullRequestReviewEditedEvent,
                GitHubWebhookPullRequestReviewSubmittedEvent,
                GitHubWebhookPullRequestReviewUnknownActionEvent {}
