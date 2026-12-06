package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookPullRequestLockedPullRequestRequestedReviewersTeamBuilder {

    private Boolean deleted;
    private String description;
    private String htmlUrl;
    private long id;
    private String membersUrl;
    private String name;
    private String nodeId;
    private GitHubWebhookTeamParent parent;
    private String permission;
    private GitHubWebhookTeamPrivacy privacy;
    private String repositoriesUrl;
    private String slug;
    private String url;

    private GitHubWebhookPullRequestLockedPullRequestRequestedReviewersTeamBuilder() {}

    public static GitHubWebhookPullRequestLockedPullRequestRequestedReviewersTeamBuilder builder() {
        return new GitHubWebhookPullRequestLockedPullRequestRequestedReviewersTeamBuilder();
    }

    public static GitHubWebhookPullRequestLockedPullRequestRequestedReviewersTeamBuilder builder(final GitHubWebhookPullRequestLockedPullRequestRequestedReviewersTeam from) {
        return new GitHubWebhookPullRequestLockedPullRequestRequestedReviewersTeamBuilder()
                .deleted(from.deleted())
                .description(from.description())
                .htmlUrl(from.htmlUrl())
                .id(from.id())
                .membersUrl(from.membersUrl())
                .name(from.name())
                .nodeId(from.nodeId())
                .parent(from.parent())
                .permission(from.permission())
                .privacy(from.privacy())
                .repositoriesUrl(from.repositoriesUrl())
                .slug(from.slug())
                .url(from.url());
    }

    public GitHubWebhookPullRequestLockedPullRequestRequestedReviewersTeamBuilder deleted(final Boolean deleted) {
        this.deleted = deleted;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestRequestedReviewersTeamBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestRequestedReviewersTeamBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestRequestedReviewersTeamBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestRequestedReviewersTeamBuilder membersUrl(final String membersUrl) {
        this.membersUrl = membersUrl;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestRequestedReviewersTeamBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestRequestedReviewersTeamBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestRequestedReviewersTeamBuilder parent(final GitHubWebhookTeamParent parent) {
        this.parent = parent;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestRequestedReviewersTeamBuilder permission(final String permission) {
        this.permission = permission;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestRequestedReviewersTeamBuilder privacy(final GitHubWebhookTeamPrivacy privacy) {
        this.privacy = privacy;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestRequestedReviewersTeamBuilder repositoriesUrl(final String repositoriesUrl) {
        this.repositoriesUrl = repositoriesUrl;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestRequestedReviewersTeamBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestRequestedReviewersTeamBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestRequestedReviewersTeam build() {
        return new GitHubWebhookPullRequestLockedPullRequestRequestedReviewersTeam(deleted, description, htmlUrl, id, membersUrl, name, nodeId, parent, permission, privacy, repositoriesUrl, slug, url);
    }
}
