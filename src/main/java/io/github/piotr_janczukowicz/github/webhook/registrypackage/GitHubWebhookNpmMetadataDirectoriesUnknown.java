package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public record GitHubWebhookNpmMetadataDirectoriesUnknown(
        @JsonValue Object value) implements GitHubWebhookNpmMetadataDirectories {
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public GitHubWebhookNpmMetadataDirectoriesUnknown {
        requireNonNull(value, "value");
    }
}
