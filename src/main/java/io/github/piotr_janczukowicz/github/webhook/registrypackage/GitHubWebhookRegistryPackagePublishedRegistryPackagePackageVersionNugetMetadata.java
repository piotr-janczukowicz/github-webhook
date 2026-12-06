package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNugetMetadata(
        @Nullable GitHubWebhookNugetMetadataId id,
        @Nullable String name,
        @Nullable GitHubWebhookNugetMetadataValue value) {}
