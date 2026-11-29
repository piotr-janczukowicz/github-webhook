package io.github.piotr_janczukowicz.github.webhook.deploymentreview;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookDeploymentReviewUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookDeploymentReviewEvent {
    public GitHubWebhookDeploymentReviewUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
