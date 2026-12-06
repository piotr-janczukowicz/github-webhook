package io.github.piotr_janczukowicz.github.webhook.packageevents;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;

@Generated
public final class GitHubWebhookPackagePublishedPackagePackageVersionReleaseBuilder {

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

    private GitHubWebhookPackagePublishedPackagePackageVersionReleaseBuilder() {}

    public static GitHubWebhookPackagePublishedPackagePackageVersionReleaseBuilder builder() {
        return new GitHubWebhookPackagePublishedPackagePackageVersionReleaseBuilder();
    }

    public static GitHubWebhookPackagePublishedPackagePackageVersionReleaseBuilder builder(final GitHubWebhookPackagePublishedPackagePackageVersionRelease from) {
        return new GitHubWebhookPackagePublishedPackagePackageVersionReleaseBuilder()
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

    public GitHubWebhookPackagePublishedPackagePackageVersionReleaseBuilder author(final GitHubWebhookUser author) {
        this.author = author;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionReleaseBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionReleaseBuilder draft(final boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionReleaseBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionReleaseBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionReleaseBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionReleaseBuilder prerelease(final boolean prerelease) {
        this.prerelease = prerelease;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionReleaseBuilder publishedAt(final Instant publishedAt) {
        this.publishedAt = publishedAt;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionReleaseBuilder tagName(final String tagName) {
        this.tagName = tagName;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionReleaseBuilder targetCommitish(final String targetCommitish) {
        this.targetCommitish = targetCommitish;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionReleaseBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionRelease build() {
        return new GitHubWebhookPackagePublishedPackagePackageVersionRelease(author, createdAt, draft, htmlUrl, id, name, prerelease, publishedAt, tagName, targetCommitish, url);
    }
}
