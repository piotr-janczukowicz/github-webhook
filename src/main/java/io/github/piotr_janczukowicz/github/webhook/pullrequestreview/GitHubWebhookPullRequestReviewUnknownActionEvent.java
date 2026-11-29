package io.github.piotr_janczukowicz.github.webhook.pullrequestreview;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookPullRequestReviewUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookPullRequestReviewEvent {
    public GitHubWebhookPullRequestReviewUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
