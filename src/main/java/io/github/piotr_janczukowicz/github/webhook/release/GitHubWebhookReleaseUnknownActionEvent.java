package io.github.piotr_janczukowicz.github.webhook.release;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookReleaseUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookReleaseEvent {
    public GitHubWebhookReleaseUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
