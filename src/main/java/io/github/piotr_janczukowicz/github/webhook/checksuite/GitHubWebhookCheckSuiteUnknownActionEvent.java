package io.github.piotr_janczukowicz.github.webhook.checksuite;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookCheckSuiteUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookCheckSuiteEvent {
    public GitHubWebhookCheckSuiteUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
