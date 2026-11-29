package io.github.piotr_janczukowicz.github.webhook.dismissalrequestsecretscanning;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookDismissalRequestSecretScanningUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload)
        implements GitHubWebhookDismissalRequestSecretScanningEvent {
    public GitHubWebhookDismissalRequestSecretScanningUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
