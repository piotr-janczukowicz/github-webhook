package io.github.piotr_janczukowicz.github.webhook.pullrequestreviewthread;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookPullRequestReviewThreadEvent extends GitHubWebhookEvent
        permits GitHubWebhookPullRequestReviewThreadResolvedEvent,
                GitHubWebhookPullRequestReviewThreadUnresolvedEvent,
                GitHubWebhookPullRequestReviewThreadUnknownActionEvent {}
