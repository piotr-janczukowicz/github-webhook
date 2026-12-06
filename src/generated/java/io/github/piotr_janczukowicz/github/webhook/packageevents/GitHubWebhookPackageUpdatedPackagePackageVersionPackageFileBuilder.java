package io.github.piotr_janczukowicz.github.webhook.packageevents;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubWebhookPackageUpdatedPackagePackageVersionPackageFileBuilder {

    private String contentType;
    private Instant createdAt;
    private String downloadUrl;
    private long id;
    private String md5;
    private String name;
    private String sha1;
    private String sha256;
    private long size;
    private String state;
    private Instant updatedAt;

    private GitHubWebhookPackageUpdatedPackagePackageVersionPackageFileBuilder() {}

    public static GitHubWebhookPackageUpdatedPackagePackageVersionPackageFileBuilder builder() {
        return new GitHubWebhookPackageUpdatedPackagePackageVersionPackageFileBuilder();
    }

    public static GitHubWebhookPackageUpdatedPackagePackageVersionPackageFileBuilder builder(final GitHubWebhookPackageUpdatedPackagePackageVersionPackageFile from) {
        return new GitHubWebhookPackageUpdatedPackagePackageVersionPackageFileBuilder()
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

    public GitHubWebhookPackageUpdatedPackagePackageVersionPackageFileBuilder contentType(final String contentType) {
        this.contentType = contentType;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionPackageFileBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionPackageFileBuilder downloadUrl(final String downloadUrl) {
        this.downloadUrl = downloadUrl;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionPackageFileBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionPackageFileBuilder md5(final String md5) {
        this.md5 = md5;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionPackageFileBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionPackageFileBuilder sha1(final String sha1) {
        this.sha1 = sha1;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionPackageFileBuilder sha256(final String sha256) {
        this.sha256 = sha256;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionPackageFileBuilder size(final long size) {
        this.size = size;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionPackageFileBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionPackageFileBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionPackageFile build() {
        return new GitHubWebhookPackageUpdatedPackagePackageVersionPackageFile(contentType, createdAt, downloadUrl, id, md5, name, sha1, sha256, size, state, updatedAt);
    }
}
