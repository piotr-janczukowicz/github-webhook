package io.github.piotr_janczukowicz.github.webhook.deploymentprotectionrule;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookDeploymentProtectionRuleUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookDeploymentProtectionRuleEvent {
    public GitHubWebhookDeploymentProtectionRuleUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
