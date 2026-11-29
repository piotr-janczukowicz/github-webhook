package io.github.piotr_janczukowicz.github.webhook.organizationcustomproperty;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import java.util.List;

public record GitHubWebhookCustomPropertyForOrganizationDefaultValueUnknown(
        @JsonValue Object value) implements GitHubWebhookCustomPropertyForOrganizationDefaultValue {
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public GitHubWebhookCustomPropertyForOrganizationDefaultValueUnknown {
        requireNonNull(value, "value");
    }

    @Override
    public List<String> values() {
        return List.of();
    }
}
