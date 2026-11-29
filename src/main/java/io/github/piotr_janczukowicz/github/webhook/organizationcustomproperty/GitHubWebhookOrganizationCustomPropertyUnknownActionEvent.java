package io.github.piotr_janczukowicz.github.webhook.organizationcustomproperty;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookOrganizationCustomPropertyUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookOrganizationCustomPropertyEvent {
    public GitHubWebhookOrganizationCustomPropertyUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
