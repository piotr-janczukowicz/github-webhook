package io.github.piotr_janczukowicz.github.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import java.util.List;

public record GitHubWebhookCustomPropertyValueValueUnknown(
        @JsonValue Object value) implements GitHubWebhookCustomPropertyValueValue {
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public GitHubWebhookCustomPropertyValueValueUnknown {
        requireNonNull(value, "value");
    }

    @Override
    public List<String> values() {
        return List.of();
    }
}
