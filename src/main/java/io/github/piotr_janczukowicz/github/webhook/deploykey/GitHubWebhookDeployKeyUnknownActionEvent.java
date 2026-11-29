package io.github.piotr_janczukowicz.github.webhook.deploykey;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookDeployKeyUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookDeployKeyEvent {
    public GitHubWebhookDeployKeyUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
