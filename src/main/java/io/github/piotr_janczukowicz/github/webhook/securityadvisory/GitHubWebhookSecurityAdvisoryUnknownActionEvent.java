package io.github.piotr_janczukowicz.github.webhook.securityadvisory;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookSecurityAdvisoryUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookSecurityAdvisoryEvent {
    public GitHubWebhookSecurityAdvisoryUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
