package io.github.piotr_janczukowicz.github.webhook.repositoryadvisory;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookTeamSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookTeamType;

@Generated
public final class GitHubWebhookTeamBuilder {

    private long id;
    private String nodeId;
    private String name;
    private String slug;
    private String description;
    private String privacy;
    private String notificationSetting;
    private String permission;
    private GitHubWebhookTeamPermissions permissions;
    private String url;
    private String htmlUrl;
    private String membersUrl;
    private String repositoriesUrl;
    private GitHubWebhookTeamType type;
    private GitHubWebhookTeamAccessSource accessSource;
    private Long organizationId;
    private Long enterpriseId;
    private GitHubWebhookTeamSimple parent;

    private GitHubWebhookTeamBuilder() {}

    public static GitHubWebhookTeamBuilder builder() {
        return new GitHubWebhookTeamBuilder();
    }

    public static GitHubWebhookTeamBuilder builder(final GitHubWebhookTeam from) {
        return new GitHubWebhookTeamBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .name(from.name())
                .slug(from.slug())
                .description(from.description())
                .privacy(from.privacy())
                .notificationSetting(from.notificationSetting())
                .permission(from.permission())
                .permissions(from.permissions())
                .url(from.url())
                .htmlUrl(from.htmlUrl())
                .membersUrl(from.membersUrl())
                .repositoriesUrl(from.repositoriesUrl())
                .type(from.type())
                .accessSource(from.accessSource())
                .organizationId(from.organizationId())
                .enterpriseId(from.enterpriseId())
                .parent(from.parent());
    }

    public GitHubWebhookTeamBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookTeamBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookTeamBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookTeamBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitHubWebhookTeamBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookTeamBuilder privacy(final String privacy) {
        this.privacy = privacy;
        return this;
    }

    public GitHubWebhookTeamBuilder notificationSetting(final String notificationSetting) {
        this.notificationSetting = notificationSetting;
        return this;
    }

    public GitHubWebhookTeamBuilder permission(final String permission) {
        this.permission = permission;
        return this;
    }

    public GitHubWebhookTeamBuilder permissions(final GitHubWebhookTeamPermissions permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubWebhookTeamBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookTeamBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookTeamBuilder membersUrl(final String membersUrl) {
        this.membersUrl = membersUrl;
        return this;
    }

    public GitHubWebhookTeamBuilder repositoriesUrl(final String repositoriesUrl) {
        this.repositoriesUrl = repositoriesUrl;
        return this;
    }

    public GitHubWebhookTeamBuilder type(final GitHubWebhookTeamType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookTeamBuilder accessSource(final GitHubWebhookTeamAccessSource accessSource) {
        this.accessSource = accessSource;
        return this;
    }

    public GitHubWebhookTeamBuilder organizationId(final Long organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitHubWebhookTeamBuilder enterpriseId(final Long enterpriseId) {
        this.enterpriseId = enterpriseId;
        return this;
    }

    public GitHubWebhookTeamBuilder parent(final GitHubWebhookTeamSimple parent) {
        this.parent = parent;
        return this;
    }

    public GitHubWebhookTeam build() {
        return new GitHubWebhookTeam(id, nodeId, name, slug, description, privacy, notificationSetting, permission, permissions, url, htmlUrl, membersUrl, repositoriesUrl, type, accessSource, organizationId, enterpriseId, parent);
    }
}
