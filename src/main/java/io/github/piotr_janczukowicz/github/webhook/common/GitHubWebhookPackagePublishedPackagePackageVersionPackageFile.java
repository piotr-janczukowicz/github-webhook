package io.github.piotr_janczukowicz.github.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookPackagePublishedPackagePackageVersionPackageFile(
        String contentType,

        Instant createdAt,

        String downloadUrl,
        long id,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String md5,
        String name,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String sha1,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String sha256,
        long size,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String state,

        Instant updatedAt) {
    public GitHubWebhookPackagePublishedPackagePackageVersionPackageFile {
        requireNonNull(contentType, "contentType");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(downloadUrl, "downloadUrl");
        requireNonNull(name, "name");
        requireNonNull(updatedAt, "updatedAt");
    }
}
