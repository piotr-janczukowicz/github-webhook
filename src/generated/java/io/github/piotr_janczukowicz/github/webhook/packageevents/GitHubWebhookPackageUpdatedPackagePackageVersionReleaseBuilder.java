package io.github.piotr_janczukowicz.github.webhook.packageevents;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;

@Generated
public final class GitHubWebhookPackageUpdatedPackagePackageVersionReleaseBuilder {

    private GitHubWebhookUser author;
    private Instant createdAt;
    private boolean draft;
    private String htmlUrl;
    private long id;
    private String name;
    private boolean prerelease;
    private Instant publishedAt;
    private String tagName;
    private String targetCommitish;
    private String url;

    private GitHubWebhookPackageUpdatedPackagePackageVersionReleaseBuilder() {}

    public static GitHubWebhookPackageUpdatedPackagePackageVersionReleaseBuilder builder() {
        return new GitHubWebhookPackageUpdatedPackagePackageVersionReleaseBuilder();
    }

    public static GitHubWebhookPackageUpdatedPackagePackageVersionReleaseBuilder builder(final GitHubWebhookPackageUpdatedPackagePackageVersionRelease from) {
        return new GitHubWebhookPackageUpdatedPackagePackageVersionReleaseBuilder()
                .author(from.author())
                .createdAt(from.createdAt())
                .draft(from.draft())
                .htmlUrl(from.htmlUrl())
                .id(from.id())
                .name(from.name())
                .prerelease(from.prerelease())
                .publishedAt(from.publishedAt())
                .tagName(from.tagName())
                .targetCommitish(from.targetCommitish())
                .url(from.url());
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionReleaseBuilder author(final GitHubWebhookUser author) {
        this.author = author;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionReleaseBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionReleaseBuilder draft(final boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionReleaseBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionReleaseBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionReleaseBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionReleaseBuilder prerelease(final boolean prerelease) {
        this.prerelease = prerelease;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionReleaseBuilder publishedAt(final Instant publishedAt) {
        this.publishedAt = publishedAt;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionReleaseBuilder tagName(final String tagName) {
        this.tagName = tagName;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionReleaseBuilder targetCommitish(final String targetCommitish) {
        this.targetCommitish = targetCommitish;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionReleaseBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionRelease build() {
        return new GitHubWebhookPackageUpdatedPackagePackageVersionRelease(author, createdAt, draft, htmlUrl, id, name, prerelease, publishedAt, tagName, targetCommitish, url);
    }
}
