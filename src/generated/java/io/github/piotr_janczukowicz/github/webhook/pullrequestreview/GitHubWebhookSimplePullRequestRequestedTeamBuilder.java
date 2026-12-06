package io.github.piotr_janczukowicz.github.webhook.pullrequestreview;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookTeamParent;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookTeamPrivacy;

@Generated
public final class GitHubWebhookSimplePullRequestRequestedTeamBuilder {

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

    private GitHubWebhookSimplePullRequestRequestedTeamBuilder() {}

    public static GitHubWebhookSimplePullRequestRequestedTeamBuilder builder() {
        return new GitHubWebhookSimplePullRequestRequestedTeamBuilder();
    }

    public static GitHubWebhookSimplePullRequestRequestedTeamBuilder builder(final GitHubWebhookSimplePullRequestRequestedTeam from) {
        return new GitHubWebhookSimplePullRequestRequestedTeamBuilder()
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

    public GitHubWebhookSimplePullRequestRequestedTeamBuilder deleted(final Boolean deleted) {
        this.deleted = deleted;
        return this;
    }

    public GitHubWebhookSimplePullRequestRequestedTeamBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookSimplePullRequestRequestedTeamBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookSimplePullRequestRequestedTeamBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookSimplePullRequestRequestedTeamBuilder membersUrl(final String membersUrl) {
        this.membersUrl = membersUrl;
        return this;
    }

    public GitHubWebhookSimplePullRequestRequestedTeamBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookSimplePullRequestRequestedTeamBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookSimplePullRequestRequestedTeamBuilder parent(final GitHubWebhookTeamParent parent) {
        this.parent = parent;
        return this;
    }

    public GitHubWebhookSimplePullRequestRequestedTeamBuilder permission(final String permission) {
        this.permission = permission;
        return this;
    }

    public GitHubWebhookSimplePullRequestRequestedTeamBuilder privacy(final GitHubWebhookTeamPrivacy privacy) {
        this.privacy = privacy;
        return this;
    }

    public GitHubWebhookSimplePullRequestRequestedTeamBuilder repositoriesUrl(final String repositoriesUrl) {
        this.repositoriesUrl = repositoriesUrl;
        return this;
    }

    public GitHubWebhookSimplePullRequestRequestedTeamBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitHubWebhookSimplePullRequestRequestedTeamBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookSimplePullRequestRequestedTeam build() {
        return new GitHubWebhookSimplePullRequestRequestedTeam(deleted, description, htmlUrl, id, membersUrl, name, nodeId, parent, permission, privacy, repositoriesUrl, slug, url);
    }
}
