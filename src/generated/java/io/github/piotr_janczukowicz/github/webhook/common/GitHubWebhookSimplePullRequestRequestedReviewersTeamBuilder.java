package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookSimplePullRequestRequestedReviewersTeamBuilder {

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

    private GitHubWebhookSimplePullRequestRequestedReviewersTeamBuilder() {}

    public static GitHubWebhookSimplePullRequestRequestedReviewersTeamBuilder builder() {
        return new GitHubWebhookSimplePullRequestRequestedReviewersTeamBuilder();
    }

    public static GitHubWebhookSimplePullRequestRequestedReviewersTeamBuilder builder(final GitHubWebhookSimplePullRequestRequestedReviewersTeam from) {
        return new GitHubWebhookSimplePullRequestRequestedReviewersTeamBuilder()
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

    public GitHubWebhookSimplePullRequestRequestedReviewersTeamBuilder deleted(final Boolean deleted) {
        this.deleted = deleted;
        return this;
    }

    public GitHubWebhookSimplePullRequestRequestedReviewersTeamBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookSimplePullRequestRequestedReviewersTeamBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookSimplePullRequestRequestedReviewersTeamBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookSimplePullRequestRequestedReviewersTeamBuilder membersUrl(final String membersUrl) {
        this.membersUrl = membersUrl;
        return this;
    }

    public GitHubWebhookSimplePullRequestRequestedReviewersTeamBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookSimplePullRequestRequestedReviewersTeamBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookSimplePullRequestRequestedReviewersTeamBuilder parent(final GitHubWebhookTeamParent parent) {
        this.parent = parent;
        return this;
    }

    public GitHubWebhookSimplePullRequestRequestedReviewersTeamBuilder permission(final String permission) {
        this.permission = permission;
        return this;
    }

    public GitHubWebhookSimplePullRequestRequestedReviewersTeamBuilder privacy(final GitHubWebhookTeamPrivacy privacy) {
        this.privacy = privacy;
        return this;
    }

    public GitHubWebhookSimplePullRequestRequestedReviewersTeamBuilder repositoriesUrl(final String repositoriesUrl) {
        this.repositoriesUrl = repositoriesUrl;
        return this;
    }

    public GitHubWebhookSimplePullRequestRequestedReviewersTeamBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitHubWebhookSimplePullRequestRequestedReviewersTeamBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookSimplePullRequestRequestedReviewersTeam build() {
        return new GitHubWebhookSimplePullRequestRequestedReviewersTeam(deleted, description, htmlUrl, id, membersUrl, name, nodeId, parent, permission, privacy, repositoriesUrl, slug, url);
    }
}
