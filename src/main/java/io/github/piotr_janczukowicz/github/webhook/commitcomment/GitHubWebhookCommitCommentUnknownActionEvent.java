package io.github.piotr_janczukowicz.github.webhook.commitcomment;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookCommitCommentUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookCommitCommentEvent {
    public GitHubWebhookCommitCommentUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
