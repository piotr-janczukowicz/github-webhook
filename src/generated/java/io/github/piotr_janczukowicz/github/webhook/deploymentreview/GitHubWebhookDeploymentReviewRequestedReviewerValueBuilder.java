package io.github.piotr_janczukowicz.github.webhook.deploymentreview;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUserType;

@Generated
public final class GitHubWebhookDeploymentReviewRequestedReviewerValueBuilder {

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

    private GitHubWebhookDeploymentReviewRequestedReviewerValueBuilder() {}

    public static GitHubWebhookDeploymentReviewRequestedReviewerValueBuilder builder() {
        return new GitHubWebhookDeploymentReviewRequestedReviewerValueBuilder();
    }

    public static GitHubWebhookDeploymentReviewRequestedReviewerValueBuilder builder(final GitHubWebhookDeploymentReviewRequestedReviewerValue from) {
        return new GitHubWebhookDeploymentReviewRequestedReviewerValueBuilder()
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

    public GitHubWebhookDeploymentReviewRequestedReviewerValueBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitHubWebhookDeploymentReviewRequestedReviewerValueBuilder deleted(final Boolean deleted) {
        this.deleted = deleted;
        return this;
    }

    public GitHubWebhookDeploymentReviewRequestedReviewerValueBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubWebhookDeploymentReviewRequestedReviewerValueBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubWebhookDeploymentReviewRequestedReviewerValueBuilder followersUrl(final String followersUrl) {
        this.followersUrl = followersUrl;
        return this;
    }

    public GitHubWebhookDeploymentReviewRequestedReviewerValueBuilder followingUrl(final String followingUrl) {
        this.followingUrl = followingUrl;
        return this;
    }

    public GitHubWebhookDeploymentReviewRequestedReviewerValueBuilder gistsUrl(final String gistsUrl) {
        this.gistsUrl = gistsUrl;
        return this;
    }

    public GitHubWebhookDeploymentReviewRequestedReviewerValueBuilder gravatarId(final String gravatarId) {
        this.gravatarId = gravatarId;
        return this;
    }

    public GitHubWebhookDeploymentReviewRequestedReviewerValueBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookDeploymentReviewRequestedReviewerValueBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookDeploymentReviewRequestedReviewerValueBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubWebhookDeploymentReviewRequestedReviewerValueBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookDeploymentReviewRequestedReviewerValueBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookDeploymentReviewRequestedReviewerValueBuilder organizationsUrl(final String organizationsUrl) {
        this.organizationsUrl = organizationsUrl;
        return this;
    }

    public GitHubWebhookDeploymentReviewRequestedReviewerValueBuilder receivedEventsUrl(final String receivedEventsUrl) {
        this.receivedEventsUrl = receivedEventsUrl;
        return this;
    }

    public GitHubWebhookDeploymentReviewRequestedReviewerValueBuilder reposUrl(final String reposUrl) {
        this.reposUrl = reposUrl;
        return this;
    }

    public GitHubWebhookDeploymentReviewRequestedReviewerValueBuilder siteAdmin(final Boolean siteAdmin) {
        this.siteAdmin = siteAdmin;
        return this;
    }

    public GitHubWebhookDeploymentReviewRequestedReviewerValueBuilder starredUrl(final String starredUrl) {
        this.starredUrl = starredUrl;
        return this;
    }

    public GitHubWebhookDeploymentReviewRequestedReviewerValueBuilder subscriptionsUrl(final String subscriptionsUrl) {
        this.subscriptionsUrl = subscriptionsUrl;
        return this;
    }

    public GitHubWebhookDeploymentReviewRequestedReviewerValueBuilder type(final GitHubWebhookUserType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookDeploymentReviewRequestedReviewerValueBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookDeploymentReviewRequestedReviewerValueBuilder userViewType(final String userViewType) {
        this.userViewType = userViewType;
        return this;
    }

    public GitHubWebhookDeploymentReviewRequestedReviewerValue build() {
        return new GitHubWebhookDeploymentReviewRequestedReviewerValue(avatarUrl, deleted, email, eventsUrl, followersUrl, followingUrl, gistsUrl, gravatarId, htmlUrl, id, login, name, nodeId, organizationsUrl, receivedEventsUrl, reposUrl, siteAdmin, starredUrl, subscriptionsUrl, type, url, userViewType);
    }
}
