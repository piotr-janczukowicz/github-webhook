package io.github.piotr_janczukowicz.github.webhook.orgblock;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookOrgBlockUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookOrgBlockEvent {
    public GitHubWebhookOrgBlockUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
