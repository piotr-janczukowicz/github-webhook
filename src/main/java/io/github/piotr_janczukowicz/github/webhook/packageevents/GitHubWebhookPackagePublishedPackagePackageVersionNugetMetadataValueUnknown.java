package io.github.piotr_janczukowicz.github.webhook.packageevents;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public record GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValueUnknown(
        @JsonValue Object value) implements GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValue {
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValueUnknown {
        requireNonNull(value, "value");
    }
}
