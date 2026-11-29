package io.github.piotr_janczukowicz.github.webhook.pullrequestreviewcomment;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookPullRequestReviewCommentUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookPullRequestReviewCommentEvent {
    public GitHubWebhookPullRequestReviewCommentUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
