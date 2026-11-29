package io.github.piotr_janczukowicz.github.webhook.label;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookLabelUnknownActionEvent(@Nullable String action, Map<String, Object> payload)
        implements GitHubWebhookLabelEvent {
    public GitHubWebhookLabelUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
