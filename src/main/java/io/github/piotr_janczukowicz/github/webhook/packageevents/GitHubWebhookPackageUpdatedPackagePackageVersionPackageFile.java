package io.github.piotr_janczukowicz.github.webhook.packageevents;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookPackageUpdatedPackagePackageVersionPackageFile(
        String contentType,

        Instant createdAt,

        String downloadUrl,
        long id,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String md5,
        String name,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String sha1,
        String sha256,
        long size,
        String state,

        Instant updatedAt) {
    public GitHubWebhookPackageUpdatedPackagePackageVersionPackageFile {
        requireNonNull(contentType, "contentType");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(downloadUrl, "downloadUrl");
        requireNonNull(name, "name");
        requireNonNull(sha256, "sha256");
        requireNonNull(state, "state");
        requireNonNull(updatedAt, "updatedAt");
    }
}
