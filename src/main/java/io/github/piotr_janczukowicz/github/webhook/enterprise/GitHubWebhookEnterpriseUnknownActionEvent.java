package io.github.piotr_janczukowicz.github.webhook.enterprise;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookEnterpriseUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookEnterpriseEvent {
    public GitHubWebhookEnterpriseUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
