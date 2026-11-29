package io.github.piotr_janczukowicz.github.webhook.branchprotectionrule;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookBranchProtectionRuleEvent extends GitHubWebhookEvent
        permits GitHubWebhookBranchProtectionRuleCreatedEvent,
                GitHubWebhookBranchProtectionRuleDeletedEvent,
                GitHubWebhookBranchProtectionRuleEditedEvent,
                GitHubWebhookBranchProtectionRuleUnknownActionEvent {}
