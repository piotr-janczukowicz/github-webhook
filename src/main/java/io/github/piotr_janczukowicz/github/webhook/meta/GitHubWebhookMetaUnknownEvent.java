package io.github.piotr_janczukowicz.github.webhook.meta;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookMetaUnknownEvent(@Nullable String action, Map<String, Object> payload)
        implements GitHubWebhookMetaEvent {
    public GitHubWebhookMetaUnknownEvent {
        requireNonNull(payload, "payload");
    }

    /**
     * Describes the event by its action and the keys of its payload, with no value, so that logging it does not write
     * the body.
     *
     * @return the description
     */
    @Override
    public String toString() {
        return "GitHubWebhookMetaUnknownEvent[action=" + action + ", payloadKeys=" + payload.keySet() + "]";
    }
}
