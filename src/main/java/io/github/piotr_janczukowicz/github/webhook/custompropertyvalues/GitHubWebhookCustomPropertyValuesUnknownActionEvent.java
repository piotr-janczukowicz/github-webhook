package io.github.piotr_janczukowicz.github.webhook.custompropertyvalues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookCustomPropertyValuesUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookCustomPropertyValuesEvent {
    public GitHubWebhookCustomPropertyValuesUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
