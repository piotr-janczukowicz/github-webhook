package io.github.piotr_janczukowicz.github.webhook.packageevents;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPackageUpdatedPackagePackageVersionDockerMetadata;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRubyGemsMetadata;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookPackageUpdatedPackagePackageVersion(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookUser author,
        String body,
        String bodyHtml,

        Instant createdAt,

        String description,
        @Nullable List<GitHubWebhookPackageUpdatedPackagePackageVersionDockerMetadata> dockerMetadata,
        @Nullable Boolean draft,
        String htmlUrl,
        long id,
        String installationCommand,
        @Nullable String manifest,
        List<Map<String, Object>> metadata,
        String name,
        List<GitHubWebhookPackageUpdatedPackagePackageVersionPackageFile> packageFiles,
        @Nullable String packageUrl,
        @Nullable Boolean prerelease,
        @Nullable GitHubWebhookPackageUpdatedPackagePackageVersionRelease release,
        @Nullable List<GitHubWebhookRubyGemsMetadata> rubygemsMetadata,
        @Nullable String sourceUrl,
        String summary,
        @Nullable String tagName,
        String targetCommitish,
        String targetOid,

        Instant updatedAt,

        String version) {
    public GitHubWebhookPackageUpdatedPackagePackageVersion {
        requireNonNull(body, "body");
        requireNonNull(bodyHtml, "bodyHtml");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(description, "description");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(installationCommand, "installationCommand");
        requireNonNull(metadata, "metadata");
        requireNonNull(name, "name");
        requireNonNull(packageFiles, "packageFiles");
        requireNonNull(summary, "summary");
        requireNonNull(targetCommitish, "targetCommitish");
        requireNonNull(targetOid, "targetOid");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(version, "version");
    }
}
