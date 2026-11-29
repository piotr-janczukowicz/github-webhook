package io.github.piotr_janczukowicz.github.webhook.deploymentprotectionrule;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;

public sealed interface GitHubWebhookDeploymentProtectionRuleEvent extends GitHubWebhookEvent
        permits GitHubWebhookDeploymentProtectionRuleRequestedEvent,
                GitHubWebhookDeploymentProtectionRuleUnknownActionEvent {}
