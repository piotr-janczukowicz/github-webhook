package io.github.piotr_janczukowicz.github.webhook.issuedependencies;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookIssueDependenciesUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookIssueDependenciesEvent {
    public GitHubWebhookIssueDependenciesUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
