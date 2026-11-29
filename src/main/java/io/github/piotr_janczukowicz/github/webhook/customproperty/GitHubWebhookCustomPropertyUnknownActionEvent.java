package io.github.piotr_janczukowicz.github.webhook.customproperty;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookCustomPropertyUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookCustomPropertyEvent {
    public GitHubWebhookCustomPropertyUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
