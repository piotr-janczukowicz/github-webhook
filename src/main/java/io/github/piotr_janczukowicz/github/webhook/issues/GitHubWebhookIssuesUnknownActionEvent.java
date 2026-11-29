package io.github.piotr_janczukowicz.github.webhook.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookIssuesUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookIssuesEvent {
    public GitHubWebhookIssuesUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
