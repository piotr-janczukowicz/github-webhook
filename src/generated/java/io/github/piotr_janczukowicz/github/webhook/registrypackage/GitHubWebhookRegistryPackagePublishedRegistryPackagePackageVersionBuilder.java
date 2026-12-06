package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPackagePublishedPackagePackageVersionPackageFile;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPackageUpdatedPackagePackageVersionDockerMetadata;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPackageVersionContainerMetadata;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRubyGemsMetadata;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBuilder {

    private GitHubWebhookRegistryPackageUpdatedRegistryPackageOwner author;
    private GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBody body;
    private String bodyHtml;
    private GitHubWebhookPackageVersionContainerMetadata containerMetadata;
    private Instant createdAt;
    private String description;
    private List<GitHubWebhookPackageUpdatedPackagePackageVersionDockerMetadata> dockerMetadata;
    private Boolean draft;
    private String htmlUrl;
    private long id;
    private String installationCommand;
    private String manifest;
    private List<Map<String, Object>> metadata;
    private String name;
    private GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadata npmMetadata;
    private List<GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNugetMetadata> nugetMetadata;
    private List<GitHubWebhookPackagePublishedPackagePackageVersionPackageFile> packageFiles;
    private String packageUrl;
    private Boolean prerelease;
    private GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionRelease release;
    private List<GitHubWebhookRubyGemsMetadata> rubygemsMetadata;
    private String summary;
    private String tagName;
    private String targetCommitish;
    private String targetOid;
    private Instant updatedAt;
    private String version;

    private GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBuilder() {}

    public static GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBuilder builder() {
        return new GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBuilder();
    }

    public static GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBuilder builder(final GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersion from) {
        return new GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBuilder()
                .author(from.author())
                .body(from.body())
                .bodyHtml(from.bodyHtml())
                .containerMetadata(from.containerMetadata())
                .createdAt(from.createdAt())
                .description(from.description())
                .dockerMetadata(from.dockerMetadata())
                .draft(from.draft())
                .htmlUrl(from.htmlUrl())
                .id(from.id())
                .installationCommand(from.installationCommand())
                .manifest(from.manifest())
                .metadata(from.metadata())
                .name(from.name())
                .npmMetadata(from.npmMetadata())
                .nugetMetadata(from.nugetMetadata())
                .packageFiles(from.packageFiles())
                .packageUrl(from.packageUrl())
                .prerelease(from.prerelease())
                .release(from.release())
                .rubygemsMetadata(from.rubygemsMetadata())
                .summary(from.summary())
                .tagName(from.tagName())
                .targetCommitish(from.targetCommitish())
                .targetOid(from.targetOid())
                .updatedAt(from.updatedAt())
                .version(from.version());
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBuilder author(final GitHubWebhookRegistryPackageUpdatedRegistryPackageOwner author) {
        this.author = author;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBuilder body(final GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBody body) {
        this.body = body;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBuilder bodyHtml(final String bodyHtml) {
        this.bodyHtml = bodyHtml;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBuilder containerMetadata(final GitHubWebhookPackageVersionContainerMetadata containerMetadata) {
        this.containerMetadata = containerMetadata;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBuilder dockerMetadata(final List<GitHubWebhookPackageUpdatedPackagePackageVersionDockerMetadata> dockerMetadata) {
        this.dockerMetadata = dockerMetadata;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBuilder draft(final Boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBuilder installationCommand(final String installationCommand) {
        this.installationCommand = installationCommand;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBuilder manifest(final String manifest) {
        this.manifest = manifest;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBuilder metadata(final List<Map<String, Object>> metadata) {
        this.metadata = metadata;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBuilder npmMetadata(final GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadata npmMetadata) {
        this.npmMetadata = npmMetadata;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBuilder nugetMetadata(final List<GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNugetMetadata> nugetMetadata) {
        this.nugetMetadata = nugetMetadata;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBuilder packageFiles(final List<GitHubWebhookPackagePublishedPackagePackageVersionPackageFile> packageFiles) {
        this.packageFiles = packageFiles;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBuilder packageUrl(final String packageUrl) {
        this.packageUrl = packageUrl;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBuilder prerelease(final Boolean prerelease) {
        this.prerelease = prerelease;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBuilder release(final GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionRelease release) {
        this.release = release;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBuilder rubygemsMetadata(final List<GitHubWebhookRubyGemsMetadata> rubygemsMetadata) {
        this.rubygemsMetadata = rubygemsMetadata;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBuilder summary(final String summary) {
        this.summary = summary;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBuilder tagName(final String tagName) {
        this.tagName = tagName;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBuilder targetCommitish(final String targetCommitish) {
        this.targetCommitish = targetCommitish;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBuilder targetOid(final String targetOid) {
        this.targetOid = targetOid;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersion build() {
        return new GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersion(author, body, bodyHtml, containerMetadata, createdAt, description, dockerMetadata, draft, htmlUrl, id, installationCommand, manifest, metadata, name, npmMetadata, nugetMetadata, packageFiles, packageUrl, prerelease, release, rubygemsMetadata, summary, tagName, targetCommitish, targetOid, updatedAt, version);
    }
}
