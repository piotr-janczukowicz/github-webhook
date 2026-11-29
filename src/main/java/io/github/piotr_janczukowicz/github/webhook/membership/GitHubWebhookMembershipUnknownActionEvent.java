package io.github.piotr_janczukowicz.github.webhook.membership;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookMembershipUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookMembershipEvent {
    public GitHubWebhookMembershipUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
