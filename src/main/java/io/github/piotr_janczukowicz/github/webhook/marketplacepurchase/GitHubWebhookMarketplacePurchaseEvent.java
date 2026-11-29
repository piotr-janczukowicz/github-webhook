package io.github.piotr_janczukowicz.github.webhook.marketplacepurchase;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookMarketplacePurchaseEvent extends GitHubWebhookEvent
        permits GitHubWebhookMarketplacePurchaseCancelledEvent,
                GitHubWebhookMarketplacePurchaseChangedEvent,
                GitHubWebhookMarketplacePurchasePendingChangeCancelledEvent,
                GitHubWebhookMarketplacePurchasePendingChangeEvent,
                GitHubWebhookMarketplacePurchasePurchasedEvent,
                GitHubWebhookMarketplacePurchaseUnknownActionEvent {}
