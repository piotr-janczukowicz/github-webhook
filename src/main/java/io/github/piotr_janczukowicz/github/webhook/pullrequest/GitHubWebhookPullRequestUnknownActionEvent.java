package io.github.piotr_janczukowicz.github.webhook.pullrequest;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookPullRequestUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookPullRequestEvent {
    public GitHubWebhookPullRequestUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
