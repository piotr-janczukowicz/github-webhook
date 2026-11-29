package io.github.piotr_janczukowicz.github.webhook.branchprotectionconfiguration;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookBranchProtectionConfigurationUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload)
        implements GitHubWebhookBranchProtectionConfigurationEvent {
    public GitHubWebhookBranchProtectionConfigurationUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
