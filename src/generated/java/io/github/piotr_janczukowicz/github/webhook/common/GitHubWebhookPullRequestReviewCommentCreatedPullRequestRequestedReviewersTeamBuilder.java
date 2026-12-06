package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookPullRequestReviewCommentCreatedPullRequestRequestedReviewersTeamBuilder {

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

    private GitHubWebhookPullRequestReviewCommentCreatedPullRequestRequestedReviewersTeamBuilder() {}

    public static GitHubWebhookPullRequestReviewCommentCreatedPullRequestRequestedReviewersTeamBuilder builder() {
        return new GitHubWebhookPullRequestReviewCommentCreatedPullRequestRequestedReviewersTeamBuilder();
    }

    public static GitHubWebhookPullRequestReviewCommentCreatedPullRequestRequestedReviewersTeamBuilder builder(final GitHubWebhookPullRequestReviewCommentCreatedPullRequestRequestedReviewersTeam from) {
        return new GitHubWebhookPullRequestReviewCommentCreatedPullRequestRequestedReviewersTeamBuilder()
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

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestRequestedReviewersTeamBuilder deleted(final Boolean deleted) {
        this.deleted = deleted;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestRequestedReviewersTeamBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestRequestedReviewersTeamBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestRequestedReviewersTeamBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestRequestedReviewersTeamBuilder membersUrl(final String membersUrl) {
        this.membersUrl = membersUrl;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestRequestedReviewersTeamBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestRequestedReviewersTeamBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestRequestedReviewersTeamBuilder parent(final GitHubWebhookTeamParent parent) {
        this.parent = parent;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestRequestedReviewersTeamBuilder permission(final String permission) {
        this.permission = permission;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestRequestedReviewersTeamBuilder privacy(final GitHubWebhookTeamPrivacy privacy) {
        this.privacy = privacy;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestRequestedReviewersTeamBuilder repositoriesUrl(final String repositoriesUrl) {
        this.repositoriesUrl = repositoriesUrl;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestRequestedReviewersTeamBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestRequestedReviewersTeamBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestRequestedReviewersTeam build() {
        return new GitHubWebhookPullRequestReviewCommentCreatedPullRequestRequestedReviewersTeam(deleted, description, htmlUrl, id, membersUrl, name, nodeId, parent, permission, privacy, repositoriesUrl, slug, url);
    }
}
