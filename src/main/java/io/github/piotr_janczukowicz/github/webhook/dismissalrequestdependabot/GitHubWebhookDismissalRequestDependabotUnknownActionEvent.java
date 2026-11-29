package io.github.piotr_janczukowicz.github.webhook.dismissalrequestdependabot;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookDismissalRequestDependabotUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookDismissalRequestDependabotEvent {
    public GitHubWebhookDismissalRequestDependabotUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
