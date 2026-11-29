package io.github.piotr_janczukowicz.github.webhook.projectsv2statusupdate;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookProjectsV2StatusUpdateUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookProjectsV2StatusUpdateEvent {
    public GitHubWebhookProjectsV2StatusUpdateUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
