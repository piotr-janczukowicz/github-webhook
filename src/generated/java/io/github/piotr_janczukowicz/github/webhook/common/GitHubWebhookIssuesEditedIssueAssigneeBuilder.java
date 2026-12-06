package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookIssuesEditedIssueAssigneeBuilder {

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
    private GitHubWebhookIssueAssigneeType type;
    private String url;

    private GitHubWebhookIssuesEditedIssueAssigneeBuilder() {}

    public static GitHubWebhookIssuesEditedIssueAssigneeBuilder builder() {
        return new GitHubWebhookIssuesEditedIssueAssigneeBuilder();
    }

    public static GitHubWebhookIssuesEditedIssueAssigneeBuilder builder(final GitHubWebhookIssuesEditedIssueAssignee from) {
        return new GitHubWebhookIssuesEditedIssueAssigneeBuilder()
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

    public GitHubWebhookIssuesEditedIssueAssigneeBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitHubWebhookIssuesEditedIssueAssigneeBuilder deleted(final Boolean deleted) {
        this.deleted = deleted;
        return this;
    }

    public GitHubWebhookIssuesEditedIssueAssigneeBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubWebhookIssuesEditedIssueAssigneeBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubWebhookIssuesEditedIssueAssigneeBuilder followersUrl(final String followersUrl) {
        this.followersUrl = followersUrl;
        return this;
    }

    public GitHubWebhookIssuesEditedIssueAssigneeBuilder followingUrl(final String followingUrl) {
        this.followingUrl = followingUrl;
        return this;
    }

    public GitHubWebhookIssuesEditedIssueAssigneeBuilder gistsUrl(final String gistsUrl) {
        this.gistsUrl = gistsUrl;
        return this;
    }

    public GitHubWebhookIssuesEditedIssueAssigneeBuilder gravatarId(final String gravatarId) {
        this.gravatarId = gravatarId;
        return this;
    }

    public GitHubWebhookIssuesEditedIssueAssigneeBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookIssuesEditedIssueAssigneeBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookIssuesEditedIssueAssigneeBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubWebhookIssuesEditedIssueAssigneeBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookIssuesEditedIssueAssigneeBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookIssuesEditedIssueAssigneeBuilder organizationsUrl(final String organizationsUrl) {
        this.organizationsUrl = organizationsUrl;
        return this;
    }

    public GitHubWebhookIssuesEditedIssueAssigneeBuilder receivedEventsUrl(final String receivedEventsUrl) {
        this.receivedEventsUrl = receivedEventsUrl;
        return this;
    }

    public GitHubWebhookIssuesEditedIssueAssigneeBuilder reposUrl(final String reposUrl) {
        this.reposUrl = reposUrl;
        return this;
    }

    public GitHubWebhookIssuesEditedIssueAssigneeBuilder siteAdmin(final Boolean siteAdmin) {
        this.siteAdmin = siteAdmin;
        return this;
    }

    public GitHubWebhookIssuesEditedIssueAssigneeBuilder starredUrl(final String starredUrl) {
        this.starredUrl = starredUrl;
        return this;
    }

    public GitHubWebhookIssuesEditedIssueAssigneeBuilder subscriptionsUrl(final String subscriptionsUrl) {
        this.subscriptionsUrl = subscriptionsUrl;
        return this;
    }

    public GitHubWebhookIssuesEditedIssueAssigneeBuilder type(final GitHubWebhookIssueAssigneeType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookIssuesEditedIssueAssigneeBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookIssuesEditedIssueAssignee build() {
        return new GitHubWebhookIssuesEditedIssueAssignee(avatarUrl, deleted, email, eventsUrl, followersUrl, followingUrl, gistsUrl, gravatarId, htmlUrl, id, login, name, nodeId, organizationsUrl, receivedEventsUrl, reposUrl, siteAdmin, starredUrl, subscriptionsUrl, type, url);
    }
}
