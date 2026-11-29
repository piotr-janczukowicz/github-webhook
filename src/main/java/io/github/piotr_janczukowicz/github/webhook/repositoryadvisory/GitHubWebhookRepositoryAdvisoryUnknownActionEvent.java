package io.github.piotr_janczukowicz.github.webhook.repositoryadvisory;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookRepositoryAdvisoryUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookRepositoryAdvisoryEvent {
    public GitHubWebhookRepositoryAdvisoryUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
