package io.github.piotr_janczukowicz.github.webhook.dismissalrequestcodescanning;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookDismissalRequestCodeScanningUnknownEvent(
        @Nullable String action, Map<String, Object> payload)
        implements GitHubWebhookDismissalRequestCodeScanningEvent {
    public GitHubWebhookDismissalRequestCodeScanningUnknownEvent {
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
        return "GitHubWebhookDismissalRequestCodeScanningUnknownEvent[action=" + action + ", payloadKeys="
                + payload.keySet() + "]";
    }
}
