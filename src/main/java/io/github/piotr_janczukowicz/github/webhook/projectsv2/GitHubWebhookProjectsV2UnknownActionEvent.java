package io.github.piotr_janczukowicz.github.webhook.projectsv2;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookProjectsV2UnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookProjectsV2Event {
    public GitHubWebhookProjectsV2UnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
