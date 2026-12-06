package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookRegistryPackagePublishedRegistryPackageRegistry(
        @Nullable String aboutUrl,
        @Nullable String name,
        @Nullable String type,
        @Nullable String url,
        @Nullable String vendor) {}
