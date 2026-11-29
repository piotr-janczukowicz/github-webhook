package io.github.piotr_janczukowicz.github.webhook.secretscanningscan;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookSecretScanningScanUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookSecretScanningScanEvent {
    public GitHubWebhookSecretScanningScanUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
