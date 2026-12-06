package io.github.piotr_janczukowicz.github.webhook.packageevents;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPackageUpdatedPackagePackageVersionDockerMetadata;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRubyGemsMetadata;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class GitHubWebhookPackageUpdatedPackagePackageVersionBuilder {

    private GitHubWebhookUser author;
    private String body;
    private String bodyHtml;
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
    private List<GitHubWebhookPackageUpdatedPackagePackageVersionPackageFile> packageFiles;
    private String packageUrl;
    private Boolean prerelease;
    private GitHubWebhookPackageUpdatedPackagePackageVersionRelease release;
    private List<GitHubWebhookRubyGemsMetadata> rubygemsMetadata;
    private String sourceUrl;
    private String summary;
    private String tagName;
    private String targetCommitish;
    private String targetOid;
    private Instant updatedAt;
    private String version;

    private GitHubWebhookPackageUpdatedPackagePackageVersionBuilder() {}

    public static GitHubWebhookPackageUpdatedPackagePackageVersionBuilder builder() {
        return new GitHubWebhookPackageUpdatedPackagePackageVersionBuilder();
    }

    public static GitHubWebhookPackageUpdatedPackagePackageVersionBuilder builder(final GitHubWebhookPackageUpdatedPackagePackageVersion from) {
        return new GitHubWebhookPackageUpdatedPackagePackageVersionBuilder()
                .author(from.author())
                .body(from.body())
                .bodyHtml(from.bodyHtml())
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

    public GitHubWebhookPackageUpdatedPackagePackageVersionBuilder author(final GitHubWebhookUser author) {
        this.author = author;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionBuilder bodyHtml(final String bodyHtml) {
        this.bodyHtml = bodyHtml;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionBuilder dockerMetadata(final List<GitHubWebhookPackageUpdatedPackagePackageVersionDockerMetadata> dockerMetadata) {
        this.dockerMetadata = dockerMetadata;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionBuilder draft(final Boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionBuilder installationCommand(final String installationCommand) {
        this.installationCommand = installationCommand;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionBuilder manifest(final String manifest) {
        this.manifest = manifest;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionBuilder metadata(final List<Map<String, Object>> metadata) {
        this.metadata = metadata;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionBuilder packageFiles(final List<GitHubWebhookPackageUpdatedPackagePackageVersionPackageFile> packageFiles) {
        this.packageFiles = packageFiles;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionBuilder packageUrl(final String packageUrl) {
        this.packageUrl = packageUrl;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionBuilder prerelease(final Boolean prerelease) {
        this.prerelease = prerelease;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionBuilder release(final GitHubWebhookPackageUpdatedPackagePackageVersionRelease release) {
        this.release = release;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionBuilder rubygemsMetadata(final List<GitHubWebhookRubyGemsMetadata> rubygemsMetadata) {
        this.rubygemsMetadata = rubygemsMetadata;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionBuilder sourceUrl(final String sourceUrl) {
        this.sourceUrl = sourceUrl;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionBuilder summary(final String summary) {
        this.summary = summary;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionBuilder tagName(final String tagName) {
        this.tagName = tagName;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionBuilder targetCommitish(final String targetCommitish) {
        this.targetCommitish = targetCommitish;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionBuilder targetOid(final String targetOid) {
        this.targetOid = targetOid;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersion build() {
        return new GitHubWebhookPackageUpdatedPackagePackageVersion(author, body, bodyHtml, createdAt, description, dockerMetadata, draft, htmlUrl, id, installationCommand, manifest, metadata, name, packageFiles, packageUrl, prerelease, release, rubygemsMetadata, sourceUrl, summary, tagName, targetCommitish, targetOid, updatedAt, version);
    }
}
