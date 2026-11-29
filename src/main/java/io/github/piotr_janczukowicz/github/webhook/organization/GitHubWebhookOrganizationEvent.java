package io.github.piotr_janczukowicz.github.webhook.organization;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookOrganizationEvent extends GitHubWebhookEvent
        permits GitHubWebhookOrganizationDeletedEvent,
                GitHubWebhookOrganizationMemberAddedEvent,
                GitHubWebhookOrganizationMemberInvitedEvent,
                GitHubWebhookOrganizationMemberRemovedEvent,
                GitHubWebhookOrganizationRenamedEvent,
                GitHubWebhookOrganizationUnknownActionEvent {}
