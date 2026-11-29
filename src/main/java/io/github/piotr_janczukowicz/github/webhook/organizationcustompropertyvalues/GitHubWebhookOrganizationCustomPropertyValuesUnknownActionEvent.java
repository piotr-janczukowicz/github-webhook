package io.github.piotr_janczukowicz.github.webhook.organizationcustompropertyvalues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookOrganizationCustomPropertyValuesUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload)
        implements GitHubWebhookOrganizationCustomPropertyValuesEvent {
    public GitHubWebhookOrganizationCustomPropertyValuesUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
