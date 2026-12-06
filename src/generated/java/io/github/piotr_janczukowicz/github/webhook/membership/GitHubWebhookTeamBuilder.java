package io.github.piotr_janczukowicz.github.webhook.membership;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookTeamNotificationSetting;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookTeamPrivacy;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookTeamType;

@Generated
public final class GitHubWebhookTeamBuilder {

    private Boolean deleted;
    private String description;
    private String htmlUrl;
    private long id;
    private String membersUrl;
    private String name;
    private String nodeId;
    private GitHubWebhookTeamParent parent;
    private String permission;
    private GitHubWebhookTeamPrivacy privacy;
    private GitHubWebhookTeamNotificationSetting notificationSetting;
    private String repositoriesUrl;
    private String slug;
    private String url;
    private GitHubWebhookTeamType type;
    private Long organizationId;
    private Long enterpriseId;

    private GitHubWebhookTeamBuilder() {}

    public static GitHubWebhookTeamBuilder builder() {
        return new GitHubWebhookTeamBuilder();
    }

    public static GitHubWebhookTeamBuilder builder(final GitHubWebhookTeam from) {
        return new GitHubWebhookTeamBuilder()
                .deleted(from.deleted())
                .description(from.description())
                .htmlUrl(from.htmlUrl())
                .id(from.id())
                .membersUrl(from.membersUrl())
                .name(from.name())
                .nodeId(from.nodeId())
                .parent(from.parent())
                .permission(from.permission())
                .privacy(from.privacy())
                .notificationSetting(from.notificationSetting())
                .repositoriesUrl(from.repositoriesUrl())
                .slug(from.slug())
                .url(from.url())
                .type(from.type())
                .organizationId(from.organizationId())
                .enterpriseId(from.enterpriseId());
    }

    public GitHubWebhookTeamBuilder deleted(final Boolean deleted) {
        this.deleted = deleted;
        return this;
    }

    public GitHubWebhookTeamBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookTeamBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookTeamBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookTeamBuilder membersUrl(final String membersUrl) {
        this.membersUrl = membersUrl;
        return this;
    }

    public GitHubWebhookTeamBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookTeamBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookTeamBuilder parent(final GitHubWebhookTeamParent parent) {
        this.parent = parent;
        return this;
    }

    public GitHubWebhookTeamBuilder permission(final String permission) {
        this.permission = permission;
        return this;
    }

    public GitHubWebhookTeamBuilder privacy(final GitHubWebhookTeamPrivacy privacy) {
        this.privacy = privacy;
        return this;
    }

    public GitHubWebhookTeamBuilder notificationSetting(final GitHubWebhookTeamNotificationSetting notificationSetting) {
        this.notificationSetting = notificationSetting;
        return this;
    }

    public GitHubWebhookTeamBuilder repositoriesUrl(final String repositoriesUrl) {
        this.repositoriesUrl = repositoriesUrl;
        return this;
    }

    public GitHubWebhookTeamBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitHubWebhookTeamBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookTeamBuilder type(final GitHubWebhookTeamType type) {
        this.type = type;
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

    public GitHubWebhookTeam build() {
        return new GitHubWebhookTeam(deleted, description, htmlUrl, id, membersUrl, name, nodeId, parent, permission, privacy, notificationSetting, repositoriesUrl, slug, url, type, organizationId, enterpriseId);
    }
}
