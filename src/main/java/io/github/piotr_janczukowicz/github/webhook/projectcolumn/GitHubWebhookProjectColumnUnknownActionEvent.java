package io.github.piotr_janczukowicz.github.webhook.projectcolumn;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookProjectColumnUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookProjectColumnEvent {
    public GitHubWebhookProjectColumnUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
