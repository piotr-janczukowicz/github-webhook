package io.github.piotr_janczukowicz.github.webhook.secretscanningalert;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookSecretScanningAlertUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookSecretScanningAlertEvent {
    public GitHubWebhookSecretScanningAlertUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
