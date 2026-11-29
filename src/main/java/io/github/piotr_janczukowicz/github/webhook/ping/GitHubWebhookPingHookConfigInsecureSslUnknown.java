package io.github.piotr_janczukowicz.github.webhook.ping;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public record GitHubWebhookPingHookConfigInsecureSslUnknown(
        @JsonValue Object value) implements GitHubWebhookPingHookConfigInsecureSsl {
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public GitHubWebhookPingHookConfigInsecureSslUnknown {
        requireNonNull(value, "value");
    }
}
