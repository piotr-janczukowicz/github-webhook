package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionPackageFileBuilder {

    private String contentType;
    private Instant createdAt;
    private String downloadUrl;
    private Long id;
    private String md5;
    private String name;
    private String sha1;
    private String sha256;
    private Long size;
    private String state;
    private Instant updatedAt;

    private GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionPackageFileBuilder() {}

    public static GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionPackageFileBuilder builder() {
        return new GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionPackageFileBuilder();
    }

    public static GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionPackageFileBuilder builder(final GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionPackageFile from) {
        return new GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionPackageFileBuilder()
                .contentType(from.contentType())
                .createdAt(from.createdAt())
                .downloadUrl(from.downloadUrl())
                .id(from.id())
                .md5(from.md5())
                .name(from.name())
                .sha1(from.sha1())
                .sha256(from.sha256())
                .size(from.size())
                .state(from.state())
                .updatedAt(from.updatedAt());
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionPackageFileBuilder contentType(final String contentType) {
        this.contentType = contentType;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionPackageFileBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionPackageFileBuilder downloadUrl(final String downloadUrl) {
        this.downloadUrl = downloadUrl;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionPackageFileBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionPackageFileBuilder md5(final String md5) {
        this.md5 = md5;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionPackageFileBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionPackageFileBuilder sha1(final String sha1) {
        this.sha1 = sha1;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionPackageFileBuilder sha256(final String sha256) {
        this.sha256 = sha256;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionPackageFileBuilder size(final Long size) {
        this.size = size;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionPackageFileBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionPackageFileBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionPackageFile build() {
        return new GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionPackageFile(contentType, createdAt, downloadUrl, id, md5, name, sha1, sha256, size, state, updatedAt);
    }
}
