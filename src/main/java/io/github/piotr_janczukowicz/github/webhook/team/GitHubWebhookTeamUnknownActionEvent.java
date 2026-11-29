package io.github.piotr_janczukowicz.github.webhook.team;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookTeamUnknownActionEvent(@Nullable String action, Map<String, Object> payload)
        implements GitHubWebhookTeamEvent {
    public GitHubWebhookTeamUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
