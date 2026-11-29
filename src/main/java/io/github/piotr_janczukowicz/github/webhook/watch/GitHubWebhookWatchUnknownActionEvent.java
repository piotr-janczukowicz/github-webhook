package io.github.piotr_janczukowicz.github.webhook.watch;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookWatchUnknownActionEvent(@Nullable String action, Map<String, Object> payload)
        implements GitHubWebhookWatchEvent {
    public GitHubWebhookWatchUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
