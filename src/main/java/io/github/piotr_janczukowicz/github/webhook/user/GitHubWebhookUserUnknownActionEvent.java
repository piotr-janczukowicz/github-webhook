package io.github.piotr_janczukowicz.github.webhook.user;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookUserUnknownActionEvent(@Nullable String action, Map<String, Object> payload)
        implements GitHubWebhookUserEvent {
    public GitHubWebhookUserUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
