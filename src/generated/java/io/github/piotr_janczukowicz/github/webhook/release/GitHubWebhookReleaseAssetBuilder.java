package io.github.piotr_janczukowicz.github.webhook.release;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUserWithoutViewType;
import java.time.Instant;

@Generated
public final class GitHubWebhookReleaseAssetBuilder {

    private String browserDownloadUrl;
    private String contentType;
    private Instant createdAt;
    private long downloadCount;
    private long id;
    private String label;
    private String name;
    private String nodeId;
    private long size;
    private String digest;
    private GitHubWebhookReleaseAssetState state;
    private Instant updatedAt;
    private GitHubWebhookUserWithoutViewType uploader;
    private String url;

    private GitHubWebhookReleaseAssetBuilder() {}

    public static GitHubWebhookReleaseAssetBuilder builder() {
        return new GitHubWebhookReleaseAssetBuilder();
    }

    public static GitHubWebhookReleaseAssetBuilder builder(final GitHubWebhookReleaseAsset from) {
        return new GitHubWebhookReleaseAssetBuilder()
                .browserDownloadUrl(from.browserDownloadUrl())
                .contentType(from.contentType())
                .createdAt(from.createdAt())
                .downloadCount(from.downloadCount())
                .id(from.id())
                .label(from.label())
                .name(from.name())
                .nodeId(from.nodeId())
                .size(from.size())
                .digest(from.digest())
                .state(from.state())
                .updatedAt(from.updatedAt())
                .uploader(from.uploader())
                .url(from.url());
    }

    public GitHubWebhookReleaseAssetBuilder browserDownloadUrl(final String browserDownloadUrl) {
        this.browserDownloadUrl = browserDownloadUrl;
        return this;
    }

    public GitHubWebhookReleaseAssetBuilder contentType(final String contentType) {
        this.contentType = contentType;
        return this;
    }

    public GitHubWebhookReleaseAssetBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookReleaseAssetBuilder downloadCount(final long downloadCount) {
        this.downloadCount = downloadCount;
        return this;
    }

    public GitHubWebhookReleaseAssetBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookReleaseAssetBuilder label(final String label) {
        this.label = label;
        return this;
    }

    public GitHubWebhookReleaseAssetBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookReleaseAssetBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookReleaseAssetBuilder size(final long size) {
        this.size = size;
        return this;
    }

    public GitHubWebhookReleaseAssetBuilder digest(final String digest) {
        this.digest = digest;
        return this;
    }

    public GitHubWebhookReleaseAssetBuilder state(final GitHubWebhookReleaseAssetState state) {
        this.state = state;
        return this;
    }

    public GitHubWebhookReleaseAssetBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookReleaseAssetBuilder uploader(final GitHubWebhookUserWithoutViewType uploader) {
        this.uploader = uploader;
        return this;
    }

    public GitHubWebhookReleaseAssetBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookReleaseAsset build() {
        return new GitHubWebhookReleaseAsset(browserDownloadUrl, contentType, createdAt, downloadCount, id, label, name, nodeId, size, digest, state, updatedAt, uploader, url);
    }
}
