package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookOrganizationSimpleBuilder {

    private String login;
    private long id;
    private String nodeId;
    private String url;
    private String reposUrl;
    private String eventsUrl;
    private String hooksUrl;
    private String issuesUrl;
    private String membersUrl;
    private String publicMembersUrl;
    private String avatarUrl;
    private String description;

    private GitHubWebhookOrganizationSimpleBuilder() {}

    public static GitHubWebhookOrganizationSimpleBuilder builder() {
        return new GitHubWebhookOrganizationSimpleBuilder();
    }

    public static GitHubWebhookOrganizationSimpleBuilder builder(final GitHubWebhookOrganizationSimple from) {
        return new GitHubWebhookOrganizationSimpleBuilder()
                .login(from.login())
                .id(from.id())
                .nodeId(from.nodeId())
                .url(from.url())
                .reposUrl(from.reposUrl())
                .eventsUrl(from.eventsUrl())
                .hooksUrl(from.hooksUrl())
                .issuesUrl(from.issuesUrl())
                .membersUrl(from.membersUrl())
                .publicMembersUrl(from.publicMembersUrl())
                .avatarUrl(from.avatarUrl())
                .description(from.description());
    }

    public GitHubWebhookOrganizationSimpleBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubWebhookOrganizationSimpleBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookOrganizationSimpleBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookOrganizationSimpleBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookOrganizationSimpleBuilder reposUrl(final String reposUrl) {
        this.reposUrl = reposUrl;
        return this;
    }

    public GitHubWebhookOrganizationSimpleBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubWebhookOrganizationSimpleBuilder hooksUrl(final String hooksUrl) {
        this.hooksUrl = hooksUrl;
        return this;
    }

    public GitHubWebhookOrganizationSimpleBuilder issuesUrl(final String issuesUrl) {
        this.issuesUrl = issuesUrl;
        return this;
    }

    public GitHubWebhookOrganizationSimpleBuilder membersUrl(final String membersUrl) {
        this.membersUrl = membersUrl;
        return this;
    }

    public GitHubWebhookOrganizationSimpleBuilder publicMembersUrl(final String publicMembersUrl) {
        this.publicMembersUrl = publicMembersUrl;
        return this;
    }

    public GitHubWebhookOrganizationSimpleBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitHubWebhookOrganizationSimpleBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookOrganizationSimple build() {
        return new GitHubWebhookOrganizationSimple(login, id, nodeId, url, reposUrl, eventsUrl, hooksUrl, issuesUrl, membersUrl, publicMembersUrl, avatarUrl, description);
    }
}
