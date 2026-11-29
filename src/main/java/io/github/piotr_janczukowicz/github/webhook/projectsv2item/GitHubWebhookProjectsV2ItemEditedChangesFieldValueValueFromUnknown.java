package io.github.piotr_janczukowicz.github.webhook.projectsv2item;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public record GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFromUnknown(
        @JsonValue Object value) implements GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFrom {
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFromUnknown {
        requireNonNull(value, "value");
    }
}
