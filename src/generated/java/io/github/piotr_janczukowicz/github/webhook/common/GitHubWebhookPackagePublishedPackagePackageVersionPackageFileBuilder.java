package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubWebhookPackagePublishedPackagePackageVersionPackageFileBuilder {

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

    private GitHubWebhookPackagePublishedPackagePackageVersionPackageFileBuilder() {}

    public static GitHubWebhookPackagePublishedPackagePackageVersionPackageFileBuilder builder() {
        return new GitHubWebhookPackagePublishedPackagePackageVersionPackageFileBuilder();
    }

    public static GitHubWebhookPackagePublishedPackagePackageVersionPackageFileBuilder builder(final GitHubWebhookPackagePublishedPackagePackageVersionPackageFile from) {
        return new GitHubWebhookPackagePublishedPackagePackageVersionPackageFileBuilder()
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

    public GitHubWebhookPackagePublishedPackagePackageVersionPackageFileBuilder contentType(final String contentType) {
        this.contentType = contentType;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionPackageFileBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionPackageFileBuilder downloadUrl(final String downloadUrl) {
        this.downloadUrl = downloadUrl;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionPackageFileBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionPackageFileBuilder md5(final String md5) {
        this.md5 = md5;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionPackageFileBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionPackageFileBuilder sha1(final String sha1) {
        this.sha1 = sha1;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionPackageFileBuilder sha256(final String sha256) {
        this.sha256 = sha256;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionPackageFileBuilder size(final long size) {
        this.size = size;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionPackageFileBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionPackageFileBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionPackageFile build() {
        return new GitHubWebhookPackagePublishedPackagePackageVersionPackageFile(contentType, createdAt, downloadUrl, id, md5, name, sha1, sha256, size, state, updatedAt);
    }
}
