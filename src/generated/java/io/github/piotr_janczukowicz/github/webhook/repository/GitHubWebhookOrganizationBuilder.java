package io.github.piotr_janczukowicz.github.webhook.repository;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookOrganizationBuilder {

    private String avatarUrl;
    private String description;
    private String eventsUrl;
    private String hooksUrl;
    private String htmlUrl;
    private long id;
    private String issuesUrl;
    private String login;
    private String membersUrl;
    private String nodeId;
    private String publicMembersUrl;
    private String reposUrl;
    private String url;

    private GitHubWebhookOrganizationBuilder() {}

    public static GitHubWebhookOrganizationBuilder builder() {
        return new GitHubWebhookOrganizationBuilder();
    }

    public static GitHubWebhookOrganizationBuilder builder(final GitHubWebhookOrganization from) {
        return new GitHubWebhookOrganizationBuilder()
                .avatarUrl(from.avatarUrl())
                .description(from.description())
                .eventsUrl(from.eventsUrl())
                .hooksUrl(from.hooksUrl())
                .htmlUrl(from.htmlUrl())
                .id(from.id())
                .issuesUrl(from.issuesUrl())
                .login(from.login())
                .membersUrl(from.membersUrl())
                .nodeId(from.nodeId())
                .publicMembersUrl(from.publicMembersUrl())
                .reposUrl(from.reposUrl())
                .url(from.url());
    }

    public GitHubWebhookOrganizationBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitHubWebhookOrganizationBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookOrganizationBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubWebhookOrganizationBuilder hooksUrl(final String hooksUrl) {
        this.hooksUrl = hooksUrl;
        return this;
    }

    public GitHubWebhookOrganizationBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookOrganizationBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookOrganizationBuilder issuesUrl(final String issuesUrl) {
        this.issuesUrl = issuesUrl;
        return this;
    }

    public GitHubWebhookOrganizationBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubWebhookOrganizationBuilder membersUrl(final String membersUrl) {
        this.membersUrl = membersUrl;
        return this;
    }

    public GitHubWebhookOrganizationBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookOrganizationBuilder publicMembersUrl(final String publicMembersUrl) {
        this.publicMembersUrl = publicMembersUrl;
        return this;
    }

    public GitHubWebhookOrganizationBuilder reposUrl(final String reposUrl) {
        this.reposUrl = reposUrl;
        return this;
    }

    public GitHubWebhookOrganizationBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookOrganization build() {
        return new GitHubWebhookOrganization(avatarUrl, description, eventsUrl, hooksUrl, htmlUrl, id, issuesUrl, login, membersUrl, nodeId, publicMembersUrl, reposUrl, url);
    }
}
