package io.github.piotr_janczukowicz.github.webhook.bypassrequestsecretscanning;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookBypassRequestSecretScanningUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookBypassRequestSecretScanningEvent {
    public GitHubWebhookBypassRequestSecretScanningUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
