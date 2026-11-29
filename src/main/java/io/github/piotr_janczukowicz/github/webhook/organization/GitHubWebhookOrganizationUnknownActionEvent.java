package io.github.piotr_janczukowicz.github.webhook.organization;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookOrganizationUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookOrganizationEvent {
    public GitHubWebhookOrganizationUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
