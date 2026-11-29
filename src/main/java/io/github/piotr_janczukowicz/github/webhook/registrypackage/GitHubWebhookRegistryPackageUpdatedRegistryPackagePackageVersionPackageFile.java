package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionPackageFile(
        @Nullable String contentType,

        @Nullable Instant createdAt,

        @Nullable String downloadUrl,
        @Nullable Long id,
        @Nullable String md5,
        @Nullable String name,
        @Nullable String sha1,
        @Nullable String sha256,
        @Nullable Long size,
        @Nullable String state,

        @Nullable Instant updatedAt) {}
