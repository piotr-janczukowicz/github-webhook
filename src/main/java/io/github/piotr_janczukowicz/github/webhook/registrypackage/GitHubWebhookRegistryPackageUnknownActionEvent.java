package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookRegistryPackageUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookRegistryPackageEvent {
    public GitHubWebhookRegistryPackageUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
