package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubWebhookSimpleUserBuilder {

    private String name;
    private String email;
    private String login;
    private long id;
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
    private boolean siteAdmin;
    private Instant starredAt;
    private String userViewType;

    private GitHubWebhookSimpleUserBuilder() {}

    public static GitHubWebhookSimpleUserBuilder builder() {
        return new GitHubWebhookSimpleUserBuilder();
    }

    public static GitHubWebhookSimpleUserBuilder builder(final GitHubWebhookSimpleUser from) {
        return new GitHubWebhookSimpleUserBuilder()
                .name(from.name())
                .email(from.email())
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
                .siteAdmin(from.siteAdmin())
                .starredAt(from.starredAt())
                .userViewType(from.userViewType());
    }

    public GitHubWebhookSimpleUserBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookSimpleUserBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubWebhookSimpleUserBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubWebhookSimpleUserBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookSimpleUserBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookSimpleUserBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitHubWebhookSimpleUserBuilder gravatarId(final String gravatarId) {
        this.gravatarId = gravatarId;
        return this;
    }

    public GitHubWebhookSimpleUserBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookSimpleUserBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookSimpleUserBuilder followersUrl(final String followersUrl) {
        this.followersUrl = followersUrl;
        return this;
    }

    public GitHubWebhookSimpleUserBuilder followingUrl(final String followingUrl) {
        this.followingUrl = followingUrl;
        return this;
    }

    public GitHubWebhookSimpleUserBuilder gistsUrl(final String gistsUrl) {
        this.gistsUrl = gistsUrl;
        return this;
    }

    public GitHubWebhookSimpleUserBuilder starredUrl(final String starredUrl) {
        this.starredUrl = starredUrl;
        return this;
    }

    public GitHubWebhookSimpleUserBuilder subscriptionsUrl(final String subscriptionsUrl) {
        this.subscriptionsUrl = subscriptionsUrl;
        return this;
    }

    public GitHubWebhookSimpleUserBuilder organizationsUrl(final String organizationsUrl) {
        this.organizationsUrl = organizationsUrl;
        return this;
    }

    public GitHubWebhookSimpleUserBuilder reposUrl(final String reposUrl) {
        this.reposUrl = reposUrl;
        return this;
    }

    public GitHubWebhookSimpleUserBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubWebhookSimpleUserBuilder receivedEventsUrl(final String receivedEventsUrl) {
        this.receivedEventsUrl = receivedEventsUrl;
        return this;
    }

    public GitHubWebhookSimpleUserBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookSimpleUserBuilder siteAdmin(final boolean siteAdmin) {
        this.siteAdmin = siteAdmin;
        return this;
    }

    public GitHubWebhookSimpleUserBuilder starredAt(final Instant starredAt) {
        this.starredAt = starredAt;
        return this;
    }

    public GitHubWebhookSimpleUserBuilder userViewType(final String userViewType) {
        this.userViewType = userViewType;
        return this;
    }

    public GitHubWebhookSimpleUser build() {
        return new GitHubWebhookSimpleUser(name, email, login, id, nodeId, avatarUrl, gravatarId, url, htmlUrl, followersUrl, followingUrl, gistsUrl, starredUrl, subscriptionsUrl, organizationsUrl, reposUrl, eventsUrl, receivedEventsUrl, type, siteAdmin, starredAt, userViewType);
    }
}
