package io.github.piotr_janczukowicz.github.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public record GitHubWebhookIssueFieldValueValueUnknown(
        @JsonValue Object value) implements GitHubWebhookIssueFieldValueValue {
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public GitHubWebhookIssueFieldValueValueUnknown {
        requireNonNull(value, "value");
    }
}
