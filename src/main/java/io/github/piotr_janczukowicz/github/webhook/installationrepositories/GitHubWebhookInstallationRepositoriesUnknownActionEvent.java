package io.github.piotr_janczukowicz.github.webhook.installationrepositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookInstallationRepositoriesUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookInstallationRepositoriesEvent {
    public GitHubWebhookInstallationRepositoriesUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
