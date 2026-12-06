package io.github.piotr_janczukowicz.github.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryIdentifier(
        GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryIdentifierType type, String value) {
    public GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryIdentifier {
        requireNonNull(type, "type");
        requireNonNull(value, "value");
    }
}
