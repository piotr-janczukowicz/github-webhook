package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookRepositoryRulesetUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookRepositoryRulesetEvent {
    public GitHubWebhookRepositoryRulesetUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
