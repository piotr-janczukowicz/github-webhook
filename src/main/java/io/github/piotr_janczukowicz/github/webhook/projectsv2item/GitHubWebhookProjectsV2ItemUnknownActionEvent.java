package io.github.piotr_janczukowicz.github.webhook.projectsv2item;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookProjectsV2ItemUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookProjectsV2ItemEvent {
    public GitHubWebhookProjectsV2ItemUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
