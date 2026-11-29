package io.github.piotr_janczukowicz.github.webhook.dependabotalert;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookDependabotAlertUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookDependabotAlertEvent {
    public GitHubWebhookDependabotAlertUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
