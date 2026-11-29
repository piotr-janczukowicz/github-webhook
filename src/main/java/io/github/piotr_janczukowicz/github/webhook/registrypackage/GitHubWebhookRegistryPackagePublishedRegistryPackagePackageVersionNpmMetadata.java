package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadata(
        @Nullable String name,
        @Nullable String version,
        @Nullable String npmUser,
        @Nullable GitHubWebhookNpmMetadataAuthor author,
        @Nullable GitHubWebhookNpmMetadataBugs bugs,

        @Nullable Map<String, Object> dependencies,

        @Nullable Map<String, Object> devDependencies,

        @Nullable Map<String, Object> peerDependencies,

        @Nullable Map<String, Object> optionalDependencies,

        @Nullable String description,
        @Nullable GitHubWebhookNpmMetadataDist dist,
        @Nullable String gitHead,
        @Nullable String homepage,
        @Nullable String license,
        @Nullable String main,
        @Nullable GitHubWebhookNpmMetadataRepository repository,

        @Nullable Map<String, Object> scripts,

        @Nullable String id,
        @Nullable String nodeVersion,
        @Nullable String npmVersion,
        @Nullable Boolean hasShrinkwrap,
        @Nullable List<String> maintainers,
        @Nullable List<String> contributors,

        @Nullable Map<String, Object> engines,

        @Nullable List<String> keywords,
        @Nullable List<String> files,

        @Nullable Map<String, Object> bin,

        @Nullable Map<String, Object> man,

        @Nullable GitHubWebhookNpmMetadataDirectories directories,
        @Nullable List<String> os,
        @Nullable List<String> cpu,
        @Nullable String readme,
        @Nullable String installationCommand,
        @Nullable Long releaseId,
        @Nullable String commitOid,
        @Nullable Boolean publishedViaActions,
        @Nullable Long deletedById) {}
