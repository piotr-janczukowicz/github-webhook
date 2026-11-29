package io.github.piotr_janczukowicz.github.webhook.member;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookMemberUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookMemberEvent {
    public GitHubWebhookMemberUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
