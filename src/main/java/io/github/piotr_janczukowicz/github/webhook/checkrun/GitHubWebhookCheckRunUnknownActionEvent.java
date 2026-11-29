package io.github.piotr_janczukowicz.github.webhook.checkrun;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookCheckRunUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookCheckRunEvent {
    public GitHubWebhookCheckRunUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
