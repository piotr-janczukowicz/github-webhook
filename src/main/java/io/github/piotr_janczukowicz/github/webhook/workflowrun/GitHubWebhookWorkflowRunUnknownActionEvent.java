package io.github.piotr_janczukowicz.github.webhook.workflowrun;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookWorkflowRunUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookWorkflowRunEvent {
    public GitHubWebhookWorkflowRunUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
