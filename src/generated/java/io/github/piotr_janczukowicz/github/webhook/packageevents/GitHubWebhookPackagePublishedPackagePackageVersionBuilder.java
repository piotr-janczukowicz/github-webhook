package io.github.piotr_janczukowicz.github.webhook.packageevents;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPackagePublishedPackagePackageVersionPackageFile;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPackageUpdatedPackagePackageVersionDockerMetadata;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPackageVersionContainerMetadata;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRubyGemsMetadata;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class GitHubWebhookPackagePublishedPackagePackageVersionBuilder {

    private GitHubWebhookUser author;
    private GitHubWebhookPackagePublishedPackagePackageVersionBody body;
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
    private GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadata npmMetadata;
    private List<GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadata> nugetMetadata;
    private List<GitHubWebhookPackagePublishedPackagePackageVersionPackageFile> packageFiles;
    private String packageUrl;
    private Boolean prerelease;
    private GitHubWebhookPackagePublishedPackagePackageVersionRelease release;
    private List<GitHubWebhookRubyGemsMetadata> rubygemsMetadata;
    private String sourceUrl;
    private String summary;
    private String tagName;
    private String targetCommitish;
    private String targetOid;
    private Instant updatedAt;
    private String version;

    private GitHubWebhookPackagePublishedPackagePackageVersionBuilder() {}

    public static GitHubWebhookPackagePublishedPackagePackageVersionBuilder builder() {
        return new GitHubWebhookPackagePublishedPackagePackageVersionBuilder();
    }

    public static GitHubWebhookPackagePublishedPackagePackageVersionBuilder builder(final GitHubWebhookPackagePublishedPackagePackageVersion from) {
        return new GitHubWebhookPackagePublishedPackagePackageVersionBuilder()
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
                .sourceUrl(from.sourceUrl())
                .summary(from.summary())
                .tagName(from.tagName())
                .targetCommitish(from.targetCommitish())
                .targetOid(from.targetOid())
                .updatedAt(from.updatedAt())
                .version(from.version());
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionBuilder author(final GitHubWebhookUser author) {
        this.author = author;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionBuilder body(final GitHubWebhookPackagePublishedPackagePackageVersionBody body) {
        this.body = body;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionBuilder bodyHtml(final String bodyHtml) {
        this.bodyHtml = bodyHtml;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionBuilder containerMetadata(final GitHubWebhookPackageVersionContainerMetadata containerMetadata) {
        this.containerMetadata = containerMetadata;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionBuilder dockerMetadata(final List<GitHubWebhookPackageUpdatedPackagePackageVersionDockerMetadata> dockerMetadata) {
        this.dockerMetadata = dockerMetadata;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionBuilder draft(final Boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionBuilder installationCommand(final String installationCommand) {
        this.installationCommand = installationCommand;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionBuilder manifest(final String manifest) {
        this.manifest = manifest;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionBuilder metadata(final List<Map<String, Object>> metadata) {
        this.metadata = metadata;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionBuilder npmMetadata(final GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadata npmMetadata) {
        this.npmMetadata = npmMetadata;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionBuilder nugetMetadata(final List<GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadata> nugetMetadata) {
        this.nugetMetadata = nugetMetadata;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionBuilder packageFiles(final List<GitHubWebhookPackagePublishedPackagePackageVersionPackageFile> packageFiles) {
        this.packageFiles = packageFiles;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionBuilder packageUrl(final String packageUrl) {
        this.packageUrl = packageUrl;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionBuilder prerelease(final Boolean prerelease) {
        this.prerelease = prerelease;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionBuilder release(final GitHubWebhookPackagePublishedPackagePackageVersionRelease release) {
        this.release = release;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionBuilder rubygemsMetadata(final List<GitHubWebhookRubyGemsMetadata> rubygemsMetadata) {
        this.rubygemsMetadata = rubygemsMetadata;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionBuilder sourceUrl(final String sourceUrl) {
        this.sourceUrl = sourceUrl;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionBuilder summary(final String summary) {
        this.summary = summary;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionBuilder tagName(final String tagName) {
        this.tagName = tagName;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionBuilder targetCommitish(final String targetCommitish) {
        this.targetCommitish = targetCommitish;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionBuilder targetOid(final String targetOid) {
        this.targetOid = targetOid;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersion build() {
        return new GitHubWebhookPackagePublishedPackagePackageVersion(author, body, bodyHtml, containerMetadata, createdAt, description, dockerMetadata, draft, htmlUrl, id, installationCommand, manifest, metadata, name, npmMetadata, nugetMetadata, packageFiles, packageUrl, prerelease, release, rubygemsMetadata, sourceUrl, summary, tagName, targetCommitish, targetOid, updatedAt, version);
    }
}
