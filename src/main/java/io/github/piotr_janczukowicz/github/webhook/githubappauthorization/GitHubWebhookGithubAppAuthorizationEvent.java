package io.github.piotr_janczukowicz.github.webhook.githubappauthorization;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookGithubAppAuthorizationEvent extends GitHubWebhookEvent
        permits GitHubWebhookGithubAppAuthorizationRevokedEvent,
                GitHubWebhookGithubAppAuthorizationUnknownActionEvent {}
