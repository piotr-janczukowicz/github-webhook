package io.github.piotr_janczukowicz.github.webhook.packageevents;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookPackageUpdatedPackageRegistry(
        String aboutUrl, String name, String type, String url, String vendor) {
    public GitHubWebhookPackageUpdatedPackageRegistry {
        requireNonNull(aboutUrl, "aboutUrl");
        requireNonNull(name, "name");
        requireNonNull(type, "type");
        requireNonNull(url, "url");
        requireNonNull(vendor, "vendor");
    }
}
