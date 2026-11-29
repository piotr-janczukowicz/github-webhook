package io.github.piotr_janczukowicz.github.webhook.sponsorship;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookSponsorshipUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookSponsorshipEvent {
    public GitHubWebhookSponsorshipUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
