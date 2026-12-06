package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionReleaseBuilder {

    private GitHubWebhookRegistryPackageUpdatedRegistryPackageOwner author;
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

    private GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionReleaseBuilder() {}

    public static GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionReleaseBuilder builder() {
        return new GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionReleaseBuilder();
    }

    public static GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionReleaseBuilder builder(final GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionRelease from) {
        return new GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionReleaseBuilder()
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

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionReleaseBuilder author(final GitHubWebhookRegistryPackageUpdatedRegistryPackageOwner author) {
        this.author = author;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionReleaseBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionReleaseBuilder draft(final boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionReleaseBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionReleaseBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionReleaseBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionReleaseBuilder prerelease(final boolean prerelease) {
        this.prerelease = prerelease;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionReleaseBuilder publishedAt(final Instant publishedAt) {
        this.publishedAt = publishedAt;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionReleaseBuilder tagName(final String tagName) {
        this.tagName = tagName;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionReleaseBuilder targetCommitish(final String targetCommitish) {
        this.targetCommitish = targetCommitish;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionReleaseBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionRelease build() {
        return new GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionRelease(author, createdAt, draft, htmlUrl, id, name, prerelease, publishedAt, tagName, targetCommitish, url);
    }
}
