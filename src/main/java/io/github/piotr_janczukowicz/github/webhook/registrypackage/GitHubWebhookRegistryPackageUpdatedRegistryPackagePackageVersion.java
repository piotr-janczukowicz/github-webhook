package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPackageUpdatedPackagePackageVersionDockerMetadata;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRubyGemsMetadata;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersion(
        GitHubWebhookRegistryPackageUpdatedRegistryPackageOwner author,
        String body,
        String bodyHtml,

        Instant createdAt,

        String description,
        @Nullable List<@Nullable GitHubWebhookPackageUpdatedPackagePackageVersionDockerMetadata> dockerMetadata,
        @Nullable Boolean draft,
        String htmlUrl,
        long id,
        String installationCommand,
        @Nullable String manifest,
        List<Map<String, Object>> metadata,
        String name,
        List<GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionPackageFile> packageFiles,
        String packageUrl,
        @Nullable Boolean prerelease,
        @Nullable GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionRelease release,
        @Nullable List<GitHubWebhookRubyGemsMetadata> rubygemsMetadata,
        String summary,
        @Nullable String tagName,
        String targetCommitish,
        String targetOid,

        Instant updatedAt,

        String version) {
    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersion {
        requireNonNull(author, "author");
        requireNonNull(body, "body");
        requireNonNull(bodyHtml, "bodyHtml");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(description, "description");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(installationCommand, "installationCommand");
        requireNonNull(metadata, "metadata");
        requireNonNull(name, "name");
        requireNonNull(packageFiles, "packageFiles");
        requireNonNull(packageUrl, "packageUrl");
        requireNonNull(summary, "summary");
        requireNonNull(targetCommitish, "targetCommitish");
        requireNonNull(targetOid, "targetOid");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(version, "version");
    }
}
