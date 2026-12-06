package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPackageUpdatedPackagePackageVersionDockerMetadata;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRubyGemsMetadata;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Generated
public final class GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionBuilder {

    private GitHubWebhookRegistryPackageUpdatedRegistryPackageOwner author;
    private String body;
    private String bodyHtml;
    private Instant createdAt;
    private String description;
    private List<@Nullable GitHubWebhookPackageUpdatedPackagePackageVersionDockerMetadata> dockerMetadata;
    private Boolean draft;
    private String htmlUrl;
    private long id;
    private String installationCommand;
    private String manifest;
    private List<Map<String, Object>> metadata;
    private String name;
    private List<GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionPackageFile> packageFiles;
    private String packageUrl;
    private Boolean prerelease;
    private GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionRelease release;
    private List<GitHubWebhookRubyGemsMetadata> rubygemsMetadata;
    private String summary;
    private String tagName;
    private String targetCommitish;
    private String targetOid;
    private Instant updatedAt;
    private String version;

    private GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionBuilder() {}

    public static GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionBuilder builder() {
        return new GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionBuilder();
    }

    public static GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionBuilder builder(final GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersion from) {
        return new GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionBuilder()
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
                .summary(from.summary())
                .tagName(from.tagName())
                .targetCommitish(from.targetCommitish())
                .targetOid(from.targetOid())
                .updatedAt(from.updatedAt())
                .version(from.version());
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionBuilder author(final GitHubWebhookRegistryPackageUpdatedRegistryPackageOwner author) {
        this.author = author;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionBuilder bodyHtml(final String bodyHtml) {
        this.bodyHtml = bodyHtml;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionBuilder dockerMetadata(final List<@Nullable GitHubWebhookPackageUpdatedPackagePackageVersionDockerMetadata> dockerMetadata) {
        this.dockerMetadata = dockerMetadata;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionBuilder draft(final Boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionBuilder installationCommand(final String installationCommand) {
        this.installationCommand = installationCommand;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionBuilder manifest(final String manifest) {
        this.manifest = manifest;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionBuilder metadata(final List<Map<String, Object>> metadata) {
        this.metadata = metadata;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionBuilder packageFiles(final List<GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionPackageFile> packageFiles) {
        this.packageFiles = packageFiles;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionBuilder packageUrl(final String packageUrl) {
        this.packageUrl = packageUrl;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionBuilder prerelease(final Boolean prerelease) {
        this.prerelease = prerelease;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionBuilder release(final GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionRelease release) {
        this.release = release;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionBuilder rubygemsMetadata(final List<GitHubWebhookRubyGemsMetadata> rubygemsMetadata) {
        this.rubygemsMetadata = rubygemsMetadata;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionBuilder summary(final String summary) {
        this.summary = summary;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionBuilder tagName(final String tagName) {
        this.tagName = tagName;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionBuilder targetCommitish(final String targetCommitish) {
        this.targetCommitish = targetCommitish;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionBuilder targetOid(final String targetOid) {
        this.targetOid = targetOid;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersion build() {
        return new GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersion(author, body, bodyHtml, createdAt, description, dockerMetadata, draft, htmlUrl, id, installationCommand, manifest, metadata, name, packageFiles, packageUrl, prerelease, release, rubygemsMetadata, summary, tagName, targetCommitish, targetOid, updatedAt, version);
    }
}
