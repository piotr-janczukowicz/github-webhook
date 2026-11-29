package io.github.piotr_janczukowicz.github.webhook.projectcard;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookProjectCardUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookProjectCardEvent {
    public GitHubWebhookProjectCardUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
