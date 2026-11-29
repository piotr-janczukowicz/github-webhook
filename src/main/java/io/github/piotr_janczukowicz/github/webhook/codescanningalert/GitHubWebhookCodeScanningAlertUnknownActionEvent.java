package io.github.piotr_janczukowicz.github.webhook.codescanningalert;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookCodeScanningAlertUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookCodeScanningAlertEvent {
    public GitHubWebhookCodeScanningAlertUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
