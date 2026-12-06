package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookRegistryPackageUpdatedRegistryPackageOwnerBuilder {

    private String avatarUrl;
    private String eventsUrl;
    private String followersUrl;
    private String followingUrl;
    private String gistsUrl;
    private String gravatarId;
    private String htmlUrl;
    private long id;
    private String login;
    private String nodeId;
    private String organizationsUrl;
    private String receivedEventsUrl;
    private String reposUrl;
    private boolean siteAdmin;
    private String starredUrl;
    private String subscriptionsUrl;
    private String type;
    private String url;
    private String userViewType;

    private GitHubWebhookRegistryPackageUpdatedRegistryPackageOwnerBuilder() {}

    public static GitHubWebhookRegistryPackageUpdatedRegistryPackageOwnerBuilder builder() {
        return new GitHubWebhookRegistryPackageUpdatedRegistryPackageOwnerBuilder();
    }

    public static GitHubWebhookRegistryPackageUpdatedRegistryPackageOwnerBuilder builder(final GitHubWebhookRegistryPackageUpdatedRegistryPackageOwner from) {
        return new GitHubWebhookRegistryPackageUpdatedRegistryPackageOwnerBuilder()
                .avatarUrl(from.avatarUrl())
                .eventsUrl(from.eventsUrl())
                .followersUrl(from.followersUrl())
                .followingUrl(from.followingUrl())
                .gistsUrl(from.gistsUrl())
                .gravatarId(from.gravatarId())
                .htmlUrl(from.htmlUrl())
                .id(from.id())
                .login(from.login())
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

    public GitHubWebhookRegistryPackageUpdatedRegistryPackageOwnerBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackageOwnerBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackageOwnerBuilder followersUrl(final String followersUrl) {
        this.followersUrl = followersUrl;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackageOwnerBuilder followingUrl(final String followingUrl) {
        this.followingUrl = followingUrl;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackageOwnerBuilder gistsUrl(final String gistsUrl) {
        this.gistsUrl = gistsUrl;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackageOwnerBuilder gravatarId(final String gravatarId) {
        this.gravatarId = gravatarId;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackageOwnerBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackageOwnerBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackageOwnerBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackageOwnerBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackageOwnerBuilder organizationsUrl(final String organizationsUrl) {
        this.organizationsUrl = organizationsUrl;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackageOwnerBuilder receivedEventsUrl(final String receivedEventsUrl) {
        this.receivedEventsUrl = receivedEventsUrl;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackageOwnerBuilder reposUrl(final String reposUrl) {
        this.reposUrl = reposUrl;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackageOwnerBuilder siteAdmin(final boolean siteAdmin) {
        this.siteAdmin = siteAdmin;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackageOwnerBuilder starredUrl(final String starredUrl) {
        this.starredUrl = starredUrl;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackageOwnerBuilder subscriptionsUrl(final String subscriptionsUrl) {
        this.subscriptionsUrl = subscriptionsUrl;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackageOwnerBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackageOwnerBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackageOwnerBuilder userViewType(final String userViewType) {
        this.userViewType = userViewType;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedRegistryPackageOwner build() {
        return new GitHubWebhookRegistryPackageUpdatedRegistryPackageOwner(avatarUrl, eventsUrl, followersUrl, followingUrl, gistsUrl, gravatarId, htmlUrl, id, login, nodeId, organizationsUrl, receivedEventsUrl, reposUrl, siteAdmin, starredUrl, subscriptionsUrl, type, url, userViewType);
    }
}
