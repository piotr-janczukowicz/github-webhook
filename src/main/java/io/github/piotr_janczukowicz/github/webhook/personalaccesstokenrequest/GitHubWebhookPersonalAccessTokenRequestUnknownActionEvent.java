package io.github.piotr_janczukowicz.github.webhook.personalaccesstokenrequest;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookPersonalAccessTokenRequestUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookPersonalAccessTokenRequestEvent {
    public GitHubWebhookPersonalAccessTokenRequestUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
