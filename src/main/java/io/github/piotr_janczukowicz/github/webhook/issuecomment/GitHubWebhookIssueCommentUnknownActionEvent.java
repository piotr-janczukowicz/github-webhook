package io.github.piotr_janczukowicz.github.webhook.issuecomment;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookIssueCommentUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookIssueCommentEvent {
    public GitHubWebhookIssueCommentUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
