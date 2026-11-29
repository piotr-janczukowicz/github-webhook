package io.github.piotr_janczukowicz.github.webhook.subissues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookSubIssuesUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookSubIssuesEvent {
    public GitHubWebhookSubIssuesUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
