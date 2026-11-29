package io.github.piotr_janczukowicz.github.webhook.repository;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookRepositoryUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookRepositoryEvent {
    public GitHubWebhookRepositoryUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
