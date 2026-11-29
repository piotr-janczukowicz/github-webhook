package io.github.piotr_janczukowicz.github.webhook.discussioncomment;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookDiscussionCommentUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookDiscussionCommentEvent {
    public GitHubWebhookDiscussionCommentUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
