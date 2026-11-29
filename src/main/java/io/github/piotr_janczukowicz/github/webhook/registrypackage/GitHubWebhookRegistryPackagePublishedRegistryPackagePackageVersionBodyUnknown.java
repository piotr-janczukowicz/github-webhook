package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public record GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBodyUnknown(
        @JsonValue Object value) implements GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBody {
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBodyUnknown {
        requireNonNull(value, "value");
    }
}
