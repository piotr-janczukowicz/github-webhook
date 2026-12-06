package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookRepositoryTemplateRepositoryOwnerBuilder {

    private String login;
    private Long id;
    private String nodeId;
    private String avatarUrl;
    private String gravatarId;
    private String url;
    private String htmlUrl;
    private String followersUrl;
    private String followingUrl;
    private String gistsUrl;
    private String starredUrl;
    private String subscriptionsUrl;
    private String organizationsUrl;
    private String reposUrl;
    private String eventsUrl;
    private String receivedEventsUrl;
    private String type;
    private Boolean siteAdmin;

    private GitHubWebhookRepositoryTemplateRepositoryOwnerBuilder() {}

    public static GitHubWebhookRepositoryTemplateRepositoryOwnerBuilder builder() {
        return new GitHubWebhookRepositoryTemplateRepositoryOwnerBuilder();
    }

    public static GitHubWebhookRepositoryTemplateRepositoryOwnerBuilder builder(final GitHubWebhookRepositoryTemplateRepositoryOwner from) {
        return new GitHubWebhookRepositoryTemplateRepositoryOwnerBuilder()
                .login(from.login())
                .id(from.id())
                .nodeId(from.nodeId())
                .avatarUrl(from.avatarUrl())
                .gravatarId(from.gravatarId())
                .url(from.url())
                .htmlUrl(from.htmlUrl())
                .followersUrl(from.followersUrl())
                .followingUrl(from.followingUrl())
                .gistsUrl(from.gistsUrl())
                .starredUrl(from.starredUrl())
                .subscriptionsUrl(from.subscriptionsUrl())
                .organizationsUrl(from.organizationsUrl())
                .reposUrl(from.reposUrl())
                .eventsUrl(from.eventsUrl())
                .receivedEventsUrl(from.receivedEventsUrl())
                .type(from.type())
                .siteAdmin(from.siteAdmin());
    }

    public GitHubWebhookRepositoryTemplateRepositoryOwnerBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubWebhookRepositoryTemplateRepositoryOwnerBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookRepositoryTemplateRepositoryOwnerBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookRepositoryTemplateRepositoryOwnerBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitHubWebhookRepositoryTemplateRepositoryOwnerBuilder gravatarId(final String gravatarId) {
        this.gravatarId = gravatarId;
        return this;
    }

    public GitHubWebhookRepositoryTemplateRepositoryOwnerBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookRepositoryTemplateRepositoryOwnerBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookRepositoryTemplateRepositoryOwnerBuilder followersUrl(final String followersUrl) {
        this.followersUrl = followersUrl;
        return this;
    }

    public GitHubWebhookRepositoryTemplateRepositoryOwnerBuilder followingUrl(final String followingUrl) {
        this.followingUrl = followingUrl;
        return this;
    }

    public GitHubWebhookRepositoryTemplateRepositoryOwnerBuilder gistsUrl(final String gistsUrl) {
        this.gistsUrl = gistsUrl;
        return this;
    }

    public GitHubWebhookRepositoryTemplateRepositoryOwnerBuilder starredUrl(final String starredUrl) {
        this.starredUrl = starredUrl;
        return this;
    }

    public GitHubWebhookRepositoryTemplateRepositoryOwnerBuilder subscriptionsUrl(final String subscriptionsUrl) {
        this.subscriptionsUrl = subscriptionsUrl;
        return this;
    }

    public GitHubWebhookRepositoryTemplateRepositoryOwnerBuilder organizationsUrl(final String organizationsUrl) {
        this.organizationsUrl = organizationsUrl;
        return this;
    }

    public GitHubWebhookRepositoryTemplateRepositoryOwnerBuilder reposUrl(final String reposUrl) {
        this.reposUrl = reposUrl;
        return this;
    }

    public GitHubWebhookRepositoryTemplateRepositoryOwnerBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubWebhookRepositoryTemplateRepositoryOwnerBuilder receivedEventsUrl(final String receivedEventsUrl) {
        this.receivedEventsUrl = receivedEventsUrl;
        return this;
    }

    public GitHubWebhookRepositoryTemplateRepositoryOwnerBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookRepositoryTemplateRepositoryOwnerBuilder siteAdmin(final Boolean siteAdmin) {
        this.siteAdmin = siteAdmin;
        return this;
    }

    public GitHubWebhookRepositoryTemplateRepositoryOwner build() {
        return new GitHubWebhookRepositoryTemplateRepositoryOwner(login, id, nodeId, avatarUrl, gravatarId, url, htmlUrl, followersUrl, followingUrl, gistsUrl, starredUrl, subscriptionsUrl, organizationsUrl, reposUrl, eventsUrl, receivedEventsUrl, type, siteAdmin);
    }
}
