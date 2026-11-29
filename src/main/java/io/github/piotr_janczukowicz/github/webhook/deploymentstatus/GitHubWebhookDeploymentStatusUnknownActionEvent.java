package io.github.piotr_janczukowicz.github.webhook.deploymentstatus;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookDeploymentStatusUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookDeploymentStatusEvent {
    public GitHubWebhookDeploymentStatusUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
