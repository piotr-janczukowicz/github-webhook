package io.github.piotr_janczukowicz.github.webhook.branchprotectionrule;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookBranchProtectionRuleUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookBranchProtectionRuleEvent {
    public GitHubWebhookBranchProtectionRuleUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
