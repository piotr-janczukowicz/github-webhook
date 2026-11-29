package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookRegistryPackageUpdatedRegistryPackage(
        Instant createdAt,

        String ecosystem,
        String htmlUrl,
        long id,
        String name,
        String namespace,
        GitHubWebhookRegistryPackageUpdatedRegistryPackageOwner owner,
        String packageType,
        GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersion packageVersion,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Map<String, Object> registry,

        Instant updatedAt) {
    public GitHubWebhookRegistryPackageUpdatedRegistryPackage {
        requireNonNull(createdAt, "createdAt");
        requireNonNull(ecosystem, "ecosystem");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(name, "name");
        requireNonNull(namespace, "namespace");
        requireNonNull(owner, "owner");
        requireNonNull(packageType, "packageType");
        requireNonNull(packageVersion, "packageVersion");
        requireNonNull(updatedAt, "updatedAt");
    }
}
