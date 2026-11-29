package io.github.piotr_janczukowicz.github.webhook.star;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookStarUnknownActionEvent(@Nullable String action, Map<String, Object> payload)
        implements GitHubWebhookStarEvent {
    public GitHubWebhookStarUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
