package io.github.piotr_janczukowicz.github.webhook.dismissalrequestcodescanning;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookDismissalRequestCodeScanningUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload)
        implements GitHubWebhookDismissalRequestCodeScanningEvent {
    public GitHubWebhookDismissalRequestCodeScanningUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
