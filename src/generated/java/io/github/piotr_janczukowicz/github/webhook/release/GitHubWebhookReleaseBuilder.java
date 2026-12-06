package io.github.piotr_janczukowicz.github.webhook.release;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookReactions;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Generated
public final class GitHubWebhookReleaseBuilder {

    private List<@Nullable GitHubWebhookReleaseAsset> assets;
    private String assetsUrl;
    private GitHubWebhookUser author;
    private String body;
    private Instant createdAt;
    private Instant updatedAt;
    private String discussionUrl;
    private boolean draft;
    private String htmlUrl;
    private long id;
    private boolean immutable;
    private String name;
    private String nodeId;
    private boolean prerelease;
    private Instant publishedAt;
    private GitHubWebhookReactions reactions;
    private String tagName;
    private String tarballUrl;
    private String targetCommitish;
    private String uploadUrl;
    private String url;
    private String zipballUrl;

    private GitHubWebhookReleaseBuilder() {}

    public static GitHubWebhookReleaseBuilder builder() {
        return new GitHubWebhookReleaseBuilder();
    }

    public static GitHubWebhookReleaseBuilder builder(final GitHubWebhookRelease from) {
        return new GitHubWebhookReleaseBuilder()
                .assets(from.assets())
                .assetsUrl(from.assetsUrl())
                .author(from.author())
                .body(from.body())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .discussionUrl(from.discussionUrl())
                .draft(from.draft())
                .htmlUrl(from.htmlUrl())
                .id(from.id())
                .immutable(from.immutable())
                .name(from.name())
                .nodeId(from.nodeId())
                .prerelease(from.prerelease())
                .publishedAt(from.publishedAt())
                .reactions(from.reactions())
                .tagName(from.tagName())
                .tarballUrl(from.tarballUrl())
                .targetCommitish(from.targetCommitish())
                .uploadUrl(from.uploadUrl())
                .url(from.url())
                .zipballUrl(from.zipballUrl());
    }

    public GitHubWebhookReleaseBuilder assets(final List<@Nullable GitHubWebhookReleaseAsset> assets) {
        this.assets = assets;
        return this;
    }

    public GitHubWebhookReleaseBuilder assetsUrl(final String assetsUrl) {
        this.assetsUrl = assetsUrl;
        return this;
    }

    public GitHubWebhookReleaseBuilder author(final GitHubWebhookUser author) {
        this.author = author;
        return this;
    }

    public GitHubWebhookReleaseBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubWebhookReleaseBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookReleaseBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookReleaseBuilder discussionUrl(final String discussionUrl) {
        this.discussionUrl = discussionUrl;
        return this;
    }

    public GitHubWebhookReleaseBuilder draft(final boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitHubWebhookReleaseBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookReleaseBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookReleaseBuilder immutable(final boolean immutable) {
        this.immutable = immutable;
        return this;
    }

    public GitHubWebhookReleaseBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookReleaseBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookReleaseBuilder prerelease(final boolean prerelease) {
        this.prerelease = prerelease;
        return this;
    }

    public GitHubWebhookReleaseBuilder publishedAt(final Instant publishedAt) {
        this.publishedAt = publishedAt;
        return this;
    }

    public GitHubWebhookReleaseBuilder reactions(final GitHubWebhookReactions reactions) {
        this.reactions = reactions;
        return this;
    }

    public GitHubWebhookReleaseBuilder tagName(final String tagName) {
        this.tagName = tagName;
        return this;
    }

    public GitHubWebhookReleaseBuilder tarballUrl(final String tarballUrl) {
        this.tarballUrl = tarballUrl;
        return this;
    }

    public GitHubWebhookReleaseBuilder targetCommitish(final String targetCommitish) {
        this.targetCommitish = targetCommitish;
        return this;
    }

    public GitHubWebhookReleaseBuilder uploadUrl(final String uploadUrl) {
        this.uploadUrl = uploadUrl;
        return this;
    }

    public GitHubWebhookReleaseBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookReleaseBuilder zipballUrl(final String zipballUrl) {
        this.zipballUrl = zipballUrl;
        return this;
    }

    public GitHubWebhookRelease build() {
        return new GitHubWebhookRelease(assets, assetsUrl, author, body, createdAt, updatedAt, discussionUrl, draft, htmlUrl, id, immutable, name, nodeId, prerelease, publishedAt, reactions, tagName, tarballUrl, targetCommitish, uploadUrl, url, zipballUrl);
    }
}
