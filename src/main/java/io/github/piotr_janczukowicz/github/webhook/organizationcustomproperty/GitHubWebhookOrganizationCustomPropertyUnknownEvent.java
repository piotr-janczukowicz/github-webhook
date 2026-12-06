package io.github.piotr_janczukowicz.github.webhook.organizationcustomproperty;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookOrganizationCustomPropertyUnknownEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookOrganizationCustomPropertyEvent {
    public GitHubWebhookOrganizationCustomPropertyUnknownEvent {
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
        return "GitHubWebhookOrganizationCustomPropertyUnknownEvent[action=" + action + ", payloadKeys="
                + payload.keySet() + "]";
    }
}
