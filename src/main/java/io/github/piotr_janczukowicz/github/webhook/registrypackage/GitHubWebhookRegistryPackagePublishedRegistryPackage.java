package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookRegistryPackagePublishedRegistryPackage(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant createdAt,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String description,
        String ecosystem,
        String htmlUrl,
        long id,
        String name,
        String namespace,
        GitHubWebhookRegistryPackageUpdatedRegistryPackageOwner owner,
        String packageType,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersion packageVersion,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookRegistryPackagePublishedRegistryPackageRegistry registry,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant updatedAt) {
    public GitHubWebhookRegistryPackagePublishedRegistryPackage {
        requireNonNull(ecosystem, "ecosystem");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(name, "name");
        requireNonNull(namespace, "namespace");
        requireNonNull(owner, "owner");
        requireNonNull(packageType, "packageType");
    }
}
