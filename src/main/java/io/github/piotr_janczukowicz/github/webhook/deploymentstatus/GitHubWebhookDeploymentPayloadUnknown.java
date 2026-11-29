package io.github.piotr_janczukowicz.github.webhook.deploymentstatus;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public record GitHubWebhookDeploymentPayloadUnknown(
        @JsonValue Object value) implements GitHubWebhookDeploymentPayload {
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public GitHubWebhookDeploymentPayloadUnknown {
        requireNonNull(value, "value");
    }
}
