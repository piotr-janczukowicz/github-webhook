package io.github.piotr_janczukowicz.github.webhook.personalaccesstokenrequest;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookPersonalAccessTokenRequestEvent extends GitHubWebhookEvent
        permits GitHubWebhookPersonalAccessTokenRequestApprovedEvent,
                GitHubWebhookPersonalAccessTokenRequestCancelledEvent,
                GitHubWebhookPersonalAccessTokenRequestCreatedEvent,
                GitHubWebhookPersonalAccessTokenRequestDeniedEvent,
                GitHubWebhookPersonalAccessTokenRequestUnknownActionEvent {}
