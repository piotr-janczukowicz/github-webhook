package io.github.piotr_janczukowicz.github.webhook.packageevents;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValueDetails(
        @Nullable String url,
        @Nullable String branch,
        @Nullable String commit,
        @Nullable String type) implements GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValue {}
