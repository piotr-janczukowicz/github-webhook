package io.github.piotr_janczukowicz.github.webhook.githubappauthorization;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookGithubAppAuthorizationUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookGithubAppAuthorizationEvent {
    public GitHubWebhookGithubAppAuthorizationUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
