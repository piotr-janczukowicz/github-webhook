package io.github.piotr_janczukowicz.github.webhook.exemptionrequestpushruleset;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookExemptionRequestPushRulesetEvent extends GitHubWebhookEvent
        permits GitHubWebhookExemptionRequestPushRulesetCancelledEvent,
                GitHubWebhookExemptionRequestPushRulesetCompletedEvent,
                GitHubWebhookExemptionRequestPushRulesetCreatedEvent,
                GitHubWebhookExemptionRequestPushRulesetResponseDismissedEvent,
                GitHubWebhookExemptionRequestPushRulesetResponseSubmittedEvent,
                GitHubWebhookExemptionRequestPushRulesetUnknownActionEvent {}
