package io.github.piotr_janczukowicz.github.webhook.installation;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookInstallationUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookInstallationEvent {
    public GitHubWebhookInstallationUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
