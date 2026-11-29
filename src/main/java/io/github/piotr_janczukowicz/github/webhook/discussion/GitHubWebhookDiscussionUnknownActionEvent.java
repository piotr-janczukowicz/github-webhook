package io.github.piotr_janczukowicz.github.webhook.discussion;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookDiscussionUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookDiscussionEvent {
    public GitHubWebhookDiscussionUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
