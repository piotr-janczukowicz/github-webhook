package io.github.piotr_janczukowicz.github.webhook.packageevents;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPackagePublishedPackagePackageVersionPackageFile;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPackageUpdatedPackagePackageVersionDockerMetadata;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPackageVersionContainerMetadata;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRubyGemsMetadata;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookPackagePublishedPackagePackageVersion(
        @Nullable GitHubWebhookUser author,
        @Nullable GitHubWebhookPackagePublishedPackagePackageVersionBody body,
        @Nullable String bodyHtml,
        @Nullable GitHubWebhookPackageVersionContainerMetadata containerMetadata,

        @Nullable Instant createdAt,

        String description,
        @Nullable List<GitHubWebhookPackageUpdatedPackagePackageVersionDockerMetadata> dockerMetadata,
        @Nullable Boolean draft,
        String htmlUrl,
        long id,
        String installationCommand,
        @Nullable String manifest,
        List<Map<String, Object>> metadata,
        String name,
        @Nullable GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadata npmMetadata,
        @Nullable List<GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadata> nugetMetadata,
        List<GitHubWebhookPackagePublishedPackagePackageVersionPackageFile> packageFiles,
        @Nullable String packageUrl,
        @Nullable Boolean prerelease,
        @Nullable GitHubWebhookPackagePublishedPackagePackageVersionRelease release,
        @Nullable List<GitHubWebhookRubyGemsMetadata> rubygemsMetadata,
        @Nullable String sourceUrl,
        String summary,
        @Nullable String tagName,
        @Nullable String targetCommitish,
        @Nullable String targetOid,

        @Nullable Instant updatedAt,

        String version) {
    public GitHubWebhookPackagePublishedPackagePackageVersion {
        requireNonNull(description, "description");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(installationCommand, "installationCommand");
        requireNonNull(metadata, "metadata");
        requireNonNull(name, "name");
        requireNonNull(packageFiles, "packageFiles");
        requireNonNull(summary, "summary");
        requireNonNull(version, "version");
    }
}
