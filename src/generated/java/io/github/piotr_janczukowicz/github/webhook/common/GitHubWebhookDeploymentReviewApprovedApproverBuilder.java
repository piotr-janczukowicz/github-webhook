package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookDeploymentReviewApprovedApproverBuilder {

    private String avatarUrl;
    private String eventsUrl;
    private String followersUrl;
    private String followingUrl;
    private String gistsUrl;
    private String gravatarId;
    private String htmlUrl;
    private Long id;
    private String login;
    private String nodeId;
    private String organizationsUrl;
    private String receivedEventsUrl;
    private String reposUrl;
    private Boolean siteAdmin;
    private String starredUrl;
    private String subscriptionsUrl;
    private String type;
    private String url;
    private String userViewType;

    private GitHubWebhookDeploymentReviewApprovedApproverBuilder() {}

    public static GitHubWebhookDeploymentReviewApprovedApproverBuilder builder() {
        return new GitHubWebhookDeploymentReviewApprovedApproverBuilder();
    }

    public static GitHubWebhookDeploymentReviewApprovedApproverBuilder builder(final GitHubWebhookDeploymentReviewApprovedApprover from) {
        return new GitHubWebhookDeploymentReviewApprovedApproverBuilder()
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

    public GitHubWebhookDeploymentReviewApprovedApproverBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitHubWebhookDeploymentReviewApprovedApproverBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubWebhookDeploymentReviewApprovedApproverBuilder followersUrl(final String followersUrl) {
        this.followersUrl = followersUrl;
        return this;
    }

    public GitHubWebhookDeploymentReviewApprovedApproverBuilder followingUrl(final String followingUrl) {
        this.followingUrl = followingUrl;
        return this;
    }

    public GitHubWebhookDeploymentReviewApprovedApproverBuilder gistsUrl(final String gistsUrl) {
        this.gistsUrl = gistsUrl;
        return this;
    }

    public GitHubWebhookDeploymentReviewApprovedApproverBuilder gravatarId(final String gravatarId) {
        this.gravatarId = gravatarId;
        return this;
    }

    public GitHubWebhookDeploymentReviewApprovedApproverBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookDeploymentReviewApprovedApproverBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookDeploymentReviewApprovedApproverBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubWebhookDeploymentReviewApprovedApproverBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookDeploymentReviewApprovedApproverBuilder organizationsUrl(final String organizationsUrl) {
        this.organizationsUrl = organizationsUrl;
        return this;
    }

    public GitHubWebhookDeploymentReviewApprovedApproverBuilder receivedEventsUrl(final String receivedEventsUrl) {
        this.receivedEventsUrl = receivedEventsUrl;
        return this;
    }

    public GitHubWebhookDeploymentReviewApprovedApproverBuilder reposUrl(final String reposUrl) {
        this.reposUrl = reposUrl;
        return this;
    }

    public GitHubWebhookDeploymentReviewApprovedApproverBuilder siteAdmin(final Boolean siteAdmin) {
        this.siteAdmin = siteAdmin;
        return this;
    }

    public GitHubWebhookDeploymentReviewApprovedApproverBuilder starredUrl(final String starredUrl) {
        this.starredUrl = starredUrl;
        return this;
    }

    public GitHubWebhookDeploymentReviewApprovedApproverBuilder subscriptionsUrl(final String subscriptionsUrl) {
        this.subscriptionsUrl = subscriptionsUrl;
        return this;
    }

    public GitHubWebhookDeploymentReviewApprovedApproverBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookDeploymentReviewApprovedApproverBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookDeploymentReviewApprovedApproverBuilder userViewType(final String userViewType) {
        this.userViewType = userViewType;
        return this;
    }

    public GitHubWebhookDeploymentReviewApprovedApprover build() {
        return new GitHubWebhookDeploymentReviewApprovedApprover(avatarUrl, eventsUrl, followersUrl, followingUrl, gistsUrl, gravatarId, htmlUrl, id, login, nodeId, organizationsUrl, receivedEventsUrl, reposUrl, siteAdmin, starredUrl, subscriptionsUrl, type, url, userViewType);
    }
}
