package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookUserBuilder {

    private String avatarUrl;
    private Boolean deleted;
    private String email;
    private String eventsUrl;
    private String followersUrl;
    private String followingUrl;
    private String gistsUrl;
    private String gravatarId;
    private String htmlUrl;
    private long id;
    private String login;
    private String name;
    private String nodeId;
    private String organizationsUrl;
    private String receivedEventsUrl;
    private String reposUrl;
    private Boolean siteAdmin;
    private String starredUrl;
    private String subscriptionsUrl;
    private GitHubWebhookUserType type;
    private String url;
    private String userViewType;

    private GitHubWebhookUserBuilder() {}

    public static GitHubWebhookUserBuilder builder() {
        return new GitHubWebhookUserBuilder();
    }

    public static GitHubWebhookUserBuilder builder(final GitHubWebhookUser from) {
        return new GitHubWebhookUserBuilder()
                .avatarUrl(from.avatarUrl())
                .deleted(from.deleted())
                .email(from.email())
                .eventsUrl(from.eventsUrl())
                .followersUrl(from.followersUrl())
                .followingUrl(from.followingUrl())
                .gistsUrl(from.gistsUrl())
                .gravatarId(from.gravatarId())
                .htmlUrl(from.htmlUrl())
                .id(from.id())
                .login(from.login())
                .name(from.name())
                .nodeId(from.nodeId())
                .organizationsUrl(from.organizationsUrl())
                .receivedEventsUrl(from.receivedEventsUrl())
                .reposUrl(from.reposUrl())
                .siteAdmin(from.siteAdmin())
                .starredUrl(from.starredUrl())
                .subscriptionsUrl(from.subscriptionsUrl())
                .type(from.type())
                .url(from.url())
                .userViewType(from.userViewType());
    }

    public GitHubWebhookUserBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitHubWebhookUserBuilder deleted(final Boolean deleted) {
        this.deleted = deleted;
        return this;
    }

    public GitHubWebhookUserBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubWebhookUserBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubWebhookUserBuilder followersUrl(final String followersUrl) {
        this.followersUrl = followersUrl;
        return this;
    }

    public GitHubWebhookUserBuilder followingUrl(final String followingUrl) {
        this.followingUrl = followingUrl;
        return this;
    }

    public GitHubWebhookUserBuilder gistsUrl(final String gistsUrl) {
        this.gistsUrl = gistsUrl;
        return this;
    }

    public GitHubWebhookUserBuilder gravatarId(final String gravatarId) {
        this.gravatarId = gravatarId;
        return this;
    }

    public GitHubWebhookUserBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookUserBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookUserBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubWebhookUserBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookUserBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookUserBuilder organizationsUrl(final String organizationsUrl) {
        this.organizationsUrl = organizationsUrl;
        return this;
    }

    public GitHubWebhookUserBuilder receivedEventsUrl(final String receivedEventsUrl) {
        this.receivedEventsUrl = receivedEventsUrl;
        return this;
    }

    public GitHubWebhookUserBuilder reposUrl(final String reposUrl) {
        this.reposUrl = reposUrl;
        return this;
    }

    public GitHubWebhookUserBuilder siteAdmin(final Boolean siteAdmin) {
        this.siteAdmin = siteAdmin;
        return this;
    }

    public GitHubWebhookUserBuilder starredUrl(final String starredUrl) {
        this.starredUrl = starredUrl;
        return this;
    }

    public GitHubWebhookUserBuilder subscriptionsUrl(final String subscriptionsUrl) {
        this.subscriptionsUrl = subscriptionsUrl;
        return this;
    }

    public GitHubWebhookUserBuilder type(final GitHubWebhookUserType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookUserBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookUserBuilder userViewType(final String userViewType) {
        this.userViewType = userViewType;
        return this;
    }

    public GitHubWebhookUser build() {
        return new GitHubWebhookUser(avatarUrl, deleted, email, eventsUrl, followersUrl, followingUrl, gistsUrl, gravatarId, htmlUrl, id, login, name, nodeId, organizationsUrl, receivedEventsUrl, reposUrl, siteAdmin, starredUrl, subscriptionsUrl, type, url, userViewType);
    }
}
