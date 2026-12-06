package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookTeamSimpleBuilder {

    private long id;
    private String nodeId;
    private String url;
    private String membersUrl;
    private String name;
    private String description;
    private String permission;
    private String privacy;
    private String notificationSetting;
    private String htmlUrl;
    private String repositoriesUrl;
    private String slug;
    private String ldapDn;
    private GitHubWebhookTeamType type;
    private Long organizationId;
    private Long enterpriseId;

    private GitHubWebhookTeamSimpleBuilder() {}

    public static GitHubWebhookTeamSimpleBuilder builder() {
        return new GitHubWebhookTeamSimpleBuilder();
    }

    public static GitHubWebhookTeamSimpleBuilder builder(final GitHubWebhookTeamSimple from) {
        return new GitHubWebhookTeamSimpleBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .url(from.url())
                .membersUrl(from.membersUrl())
                .name(from.name())
                .description(from.description())
                .permission(from.permission())
                .privacy(from.privacy())
                .notificationSetting(from.notificationSetting())
                .htmlUrl(from.htmlUrl())
                .repositoriesUrl(from.repositoriesUrl())
                .slug(from.slug())
                .ldapDn(from.ldapDn())
                .type(from.type())
                .organizationId(from.organizationId())
                .enterpriseId(from.enterpriseId());
    }

    public GitHubWebhookTeamSimpleBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookTeamSimpleBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookTeamSimpleBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookTeamSimpleBuilder membersUrl(final String membersUrl) {
        this.membersUrl = membersUrl;
        return this;
    }

    public GitHubWebhookTeamSimpleBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookTeamSimpleBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookTeamSimpleBuilder permission(final String permission) {
        this.permission = permission;
        return this;
    }

    public GitHubWebhookTeamSimpleBuilder privacy(final String privacy) {
        this.privacy = privacy;
        return this;
    }

    public GitHubWebhookTeamSimpleBuilder notificationSetting(final String notificationSetting) {
        this.notificationSetting = notificationSetting;
        return this;
    }

    public GitHubWebhookTeamSimpleBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookTeamSimpleBuilder repositoriesUrl(final String repositoriesUrl) {
        this.repositoriesUrl = repositoriesUrl;
        return this;
    }

    public GitHubWebhookTeamSimpleBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitHubWebhookTeamSimpleBuilder ldapDn(final String ldapDn) {
        this.ldapDn = ldapDn;
        return this;
    }

    public GitHubWebhookTeamSimpleBuilder type(final GitHubWebhookTeamType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookTeamSimpleBuilder organizationId(final Long organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitHubWebhookTeamSimpleBuilder enterpriseId(final Long enterpriseId) {
        this.enterpriseId = enterpriseId;
        return this;
    }

    public GitHubWebhookTeamSimple build() {
        return new GitHubWebhookTeamSimple(id, nodeId, url, membersUrl, name, description, permission, privacy, notificationSetting, htmlUrl, repositoriesUrl, slug, ldapDn, type, organizationId, enterpriseId);
    }
}
