package io.github.piotr_janczukowicz.github.webhook.branchprotectionconfiguration;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookBranchProtectionConfigurationEvent extends GitHubWebhookEvent
        permits GitHubWebhookBranchProtectionConfigurationDisabledEvent,
                GitHubWebhookBranchProtectionConfigurationEnabledEvent,
                GitHubWebhookBranchProtectionConfigurationUnknownActionEvent {}
