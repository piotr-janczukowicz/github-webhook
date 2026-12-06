package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookUserWithoutViewTypeBuilder {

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

    private GitHubWebhookUserWithoutViewTypeBuilder() {}

    public static GitHubWebhookUserWithoutViewTypeBuilder builder() {
        return new GitHubWebhookUserWithoutViewTypeBuilder();
    }

    public static GitHubWebhookUserWithoutViewTypeBuilder builder(final GitHubWebhookUserWithoutViewType from) {
        return new GitHubWebhookUserWithoutViewTypeBuilder()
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
                .url(from.url());
    }

    public GitHubWebhookUserWithoutViewTypeBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitHubWebhookUserWithoutViewTypeBuilder deleted(final Boolean deleted) {
        this.deleted = deleted;
        return this;
    }

    public GitHubWebhookUserWithoutViewTypeBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubWebhookUserWithoutViewTypeBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubWebhookUserWithoutViewTypeBuilder followersUrl(final String followersUrl) {
        this.followersUrl = followersUrl;
        return this;
    }

    public GitHubWebhookUserWithoutViewTypeBuilder followingUrl(final String followingUrl) {
        this.followingUrl = followingUrl;
        return this;
    }

    public GitHubWebhookUserWithoutViewTypeBuilder gistsUrl(final String gistsUrl) {
        this.gistsUrl = gistsUrl;
        return this;
    }

    public GitHubWebhookUserWithoutViewTypeBuilder gravatarId(final String gravatarId) {
        this.gravatarId = gravatarId;
        return this;
    }

    public GitHubWebhookUserWithoutViewTypeBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookUserWithoutViewTypeBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookUserWithoutViewTypeBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubWebhookUserWithoutViewTypeBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookUserWithoutViewTypeBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookUserWithoutViewTypeBuilder organizationsUrl(final String organizationsUrl) {
        this.organizationsUrl = organizationsUrl;
        return this;
    }

    public GitHubWebhookUserWithoutViewTypeBuilder receivedEventsUrl(final String receivedEventsUrl) {
        this.receivedEventsUrl = receivedEventsUrl;
        return this;
    }

    public GitHubWebhookUserWithoutViewTypeBuilder reposUrl(final String reposUrl) {
        this.reposUrl = reposUrl;
        return this;
    }

    public GitHubWebhookUserWithoutViewTypeBuilder siteAdmin(final Boolean siteAdmin) {
        this.siteAdmin = siteAdmin;
        return this;
    }

    public GitHubWebhookUserWithoutViewTypeBuilder starredUrl(final String starredUrl) {
        this.starredUrl = starredUrl;
        return this;
    }

    public GitHubWebhookUserWithoutViewTypeBuilder subscriptionsUrl(final String subscriptionsUrl) {
        this.subscriptionsUrl = subscriptionsUrl;
        return this;
    }

    public GitHubWebhookUserWithoutViewTypeBuilder type(final GitHubWebhookUserType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookUserWithoutViewTypeBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookUserWithoutViewType build() {
        return new GitHubWebhookUserWithoutViewType(avatarUrl, deleted, email, eventsUrl, followersUrl, followingUrl, gistsUrl, gravatarId, htmlUrl, id, login, name, nodeId, organizationsUrl, receivedEventsUrl, reposUrl, siteAdmin, starredUrl, subscriptionsUrl, type, url);
    }
}
