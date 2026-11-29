package io.github.piotr_janczukowicz.github.webhook.mergegroup;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookMergeGroupUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookMergeGroupEvent {
    public GitHubWebhookMergeGroupUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
