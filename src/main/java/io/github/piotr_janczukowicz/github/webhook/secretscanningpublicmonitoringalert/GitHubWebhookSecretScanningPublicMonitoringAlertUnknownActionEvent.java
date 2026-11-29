package io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookSecretScanningPublicMonitoringAlertUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload)
        implements GitHubWebhookSecretScanningPublicMonitoringAlertEvent {
    public GitHubWebhookSecretScanningPublicMonitoringAlertUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
