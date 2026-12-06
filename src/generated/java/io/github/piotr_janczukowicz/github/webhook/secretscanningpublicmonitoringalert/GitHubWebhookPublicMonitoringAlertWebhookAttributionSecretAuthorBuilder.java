package io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubWebhookPublicMonitoringAlertWebhookAttributionSecretAuthorBuilder {

    private String name;
    private String email;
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
    private Instant starredAt;
    private String userViewType;

    private GitHubWebhookPublicMonitoringAlertWebhookAttributionSecretAuthorBuilder() {}

    public static GitHubWebhookPublicMonitoringAlertWebhookAttributionSecretAuthorBuilder builder() {
        return new GitHubWebhookPublicMonitoringAlertWebhookAttributionSecretAuthorBuilder();
    }

    public static GitHubWebhookPublicMonitoringAlertWebhookAttributionSecretAuthorBuilder builder(final GitHubWebhookPublicMonitoringAlertWebhookAttributionSecretAuthor from) {
        return new GitHubWebhookPublicMonitoringAlertWebhookAttributionSecretAuthorBuilder()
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

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionSecretAuthorBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionSecretAuthorBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionSecretAuthorBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionSecretAuthorBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionSecretAuthorBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionSecretAuthorBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionSecretAuthorBuilder gravatarId(final String gravatarId) {
        this.gravatarId = gravatarId;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionSecretAuthorBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionSecretAuthorBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionSecretAuthorBuilder followersUrl(final String followersUrl) {
        this.followersUrl = followersUrl;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionSecretAuthorBuilder followingUrl(final String followingUrl) {
        this.followingUrl = followingUrl;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionSecretAuthorBuilder gistsUrl(final String gistsUrl) {
        this.gistsUrl = gistsUrl;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionSecretAuthorBuilder starredUrl(final String starredUrl) {
        this.starredUrl = starredUrl;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionSecretAuthorBuilder subscriptionsUrl(final String subscriptionsUrl) {
        this.subscriptionsUrl = subscriptionsUrl;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionSecretAuthorBuilder organizationsUrl(final String organizationsUrl) {
        this.organizationsUrl = organizationsUrl;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionSecretAuthorBuilder reposUrl(final String reposUrl) {
        this.reposUrl = reposUrl;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionSecretAuthorBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionSecretAuthorBuilder receivedEventsUrl(final String receivedEventsUrl) {
        this.receivedEventsUrl = receivedEventsUrl;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionSecretAuthorBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionSecretAuthorBuilder siteAdmin(final Boolean siteAdmin) {
        this.siteAdmin = siteAdmin;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionSecretAuthorBuilder starredAt(final Instant starredAt) {
        this.starredAt = starredAt;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionSecretAuthorBuilder userViewType(final String userViewType) {
        this.userViewType = userViewType;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionSecretAuthor build() {
        return new GitHubWebhookPublicMonitoringAlertWebhookAttributionSecretAuthor(name, email, login, id, nodeId, avatarUrl, gravatarId, url, htmlUrl, followersUrl, followingUrl, gistsUrl, starredUrl, subscriptionsUrl, organizationsUrl, reposUrl, eventsUrl, receivedEventsUrl, type, siteAdmin, starredAt, userViewType);
    }
}
