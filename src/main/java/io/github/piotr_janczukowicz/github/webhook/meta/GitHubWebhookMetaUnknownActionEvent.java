package io.github.piotr_janczukowicz.github.webhook.meta;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookMetaUnknownActionEvent(@Nullable String action, Map<String, Object> payload)
        implements GitHubWebhookMetaEvent {
    public GitHubWebhookMetaUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
