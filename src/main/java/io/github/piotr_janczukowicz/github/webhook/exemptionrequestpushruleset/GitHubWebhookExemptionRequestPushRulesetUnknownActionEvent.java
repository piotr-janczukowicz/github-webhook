package io.github.piotr_janczukowicz.github.webhook.exemptionrequestpushruleset;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookExemptionRequestPushRulesetUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookExemptionRequestPushRulesetEvent {
    public GitHubWebhookExemptionRequestPushRulesetUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
