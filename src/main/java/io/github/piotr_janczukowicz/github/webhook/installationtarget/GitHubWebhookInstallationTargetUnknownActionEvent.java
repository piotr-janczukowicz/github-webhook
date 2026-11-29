package io.github.piotr_janczukowicz.github.webhook.installationtarget;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookInstallationTargetUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookInstallationTargetEvent {
    public GitHubWebhookInstallationTargetUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
