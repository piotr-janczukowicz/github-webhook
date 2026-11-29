package io.github.piotr_janczukowicz.github.webhook.sponsorship;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookSponsorshipEvent extends GitHubWebhookEvent
        permits GitHubWebhookSponsorshipCancelledEvent,
                GitHubWebhookSponsorshipCreatedEvent,
                GitHubWebhookSponsorshipEditedEvent,
                GitHubWebhookSponsorshipPendingCancellationEvent,
                GitHubWebhookSponsorshipPendingTierChangeEvent,
                GitHubWebhookSponsorshipTierChangedEvent,
                GitHubWebhookSponsorshipUnknownActionEvent {}
