package io.github.piotr_janczukowicz.github.webhook.packageevents;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookPackageUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookPackageEvent {
    public GitHubWebhookPackageUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
