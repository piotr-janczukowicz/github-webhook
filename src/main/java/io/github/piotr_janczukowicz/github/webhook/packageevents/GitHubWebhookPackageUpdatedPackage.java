package io.github.piotr_janczukowicz.github.webhook.packageevents;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookPackageUpdatedPackage(
        Instant createdAt,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String description,
        String ecosystem,
        String htmlUrl,
        long id,
        String name,
        String namespace,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookUser owner,
        String packageType,
        GitHubWebhookPackageUpdatedPackagePackageVersion packageVersion,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookPackageUpdatedPackageRegistry registry,

        Instant updatedAt) {
    public GitHubWebhookPackageUpdatedPackage {
        requireNonNull(createdAt, "createdAt");
        requireNonNull(ecosystem, "ecosystem");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(name, "name");
        requireNonNull(namespace, "namespace");
        requireNonNull(packageType, "packageType");
        requireNonNull(packageVersion, "packageVersion");
        requireNonNull(updatedAt, "updatedAt");
    }
}
