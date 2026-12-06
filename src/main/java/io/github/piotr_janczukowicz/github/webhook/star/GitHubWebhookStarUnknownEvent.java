package io.github.piotr_janczukowicz.github.webhook.star;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookStarUnknownEvent(@Nullable String action, Map<String, Object> payload)
        implements GitHubWebhookStarEvent {
    public GitHubWebhookStarUnknownEvent {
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
        return "GitHubWebhookStarUnknownEvent[action=" + action + ", payloadKeys=" + payload.keySet() + "]";
    }
}
