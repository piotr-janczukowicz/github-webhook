package io.github.piotr_janczukowicz.github.webhook.secretscanningalertlocation;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookSecretScanningAlertLocationUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookSecretScanningAlertLocationEvent {
    public GitHubWebhookSecretScanningAlertLocationUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
