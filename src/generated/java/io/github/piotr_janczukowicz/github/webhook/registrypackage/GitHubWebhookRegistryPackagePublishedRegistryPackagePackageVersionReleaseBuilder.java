package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDeploymentReviewApprovedApprover;
import java.time.Instant;

@Generated
public final class GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionReleaseBuilder {

    private GitHubWebhookDeploymentReviewApprovedApprover author;
    private Instant createdAt;
    private Boolean draft;
    private String htmlUrl;
    private Long id;
    private String name;
    private Boolean prerelease;
    private Instant publishedAt;
    private String tagName;
    private String targetCommitish;
    private String url;

    private GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionReleaseBuilder() {}

    public static GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionReleaseBuilder builder() {
        return new GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionReleaseBuilder();
    }

    public static GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionReleaseBuilder builder(final GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionRelease from) {
        return new GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionReleaseBuilder()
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

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionReleaseBuilder author(final GitHubWebhookDeploymentReviewApprovedApprover author) {
        this.author = author;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionReleaseBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionReleaseBuilder draft(final Boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionReleaseBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionReleaseBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionReleaseBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionReleaseBuilder prerelease(final Boolean prerelease) {
        this.prerelease = prerelease;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionReleaseBuilder publishedAt(final Instant publishedAt) {
        this.publishedAt = publishedAt;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionReleaseBuilder tagName(final String tagName) {
        this.tagName = tagName;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionReleaseBuilder targetCommitish(final String targetCommitish) {
        this.targetCommitish = targetCommitish;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionReleaseBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionRelease build() {
        return new GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionRelease(author, createdAt, draft, htmlUrl, id, name, prerelease, publishedAt, tagName, targetCommitish, url);
    }
}
