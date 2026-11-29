package io.github.piotr_janczukowicz.github.webhook.deployment;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookDeploymentUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookDeploymentEvent {
    public GitHubWebhookDeploymentUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
