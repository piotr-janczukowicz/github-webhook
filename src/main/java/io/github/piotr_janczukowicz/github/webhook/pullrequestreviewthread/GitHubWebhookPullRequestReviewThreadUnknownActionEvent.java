package io.github.piotr_janczukowicz.github.webhook.pullrequestreviewthread;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookPullRequestReviewThreadUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookPullRequestReviewThreadEvent {
    public GitHubWebhookPullRequestReviewThreadUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
