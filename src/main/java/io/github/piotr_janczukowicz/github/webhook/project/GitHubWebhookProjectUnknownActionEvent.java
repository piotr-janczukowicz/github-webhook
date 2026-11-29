package io.github.piotr_janczukowicz.github.webhook.project;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookProjectUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookProjectEvent {
    public GitHubWebhookProjectUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
