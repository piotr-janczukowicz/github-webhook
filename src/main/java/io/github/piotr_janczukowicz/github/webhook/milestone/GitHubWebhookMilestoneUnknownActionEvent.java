package io.github.piotr_janczukowicz.github.webhook.milestone;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookMilestoneUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookMilestoneEvent {
    public GitHubWebhookMilestoneUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
