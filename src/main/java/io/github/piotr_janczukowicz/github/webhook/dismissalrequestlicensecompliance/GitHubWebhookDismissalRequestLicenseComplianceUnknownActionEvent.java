package io.github.piotr_janczukowicz.github.webhook.dismissalrequestlicensecompliance;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookDismissalRequestLicenseComplianceUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload)
        implements GitHubWebhookDismissalRequestLicenseComplianceEvent {
    public GitHubWebhookDismissalRequestLicenseComplianceUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
