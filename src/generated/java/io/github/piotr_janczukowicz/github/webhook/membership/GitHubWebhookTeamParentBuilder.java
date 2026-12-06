package io.github.piotr_janczukowicz.github.webhook.membership;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookTeamNotificationSetting;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookTeamPrivacy;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookTeamType;

@Generated
public final class GitHubWebhookTeamParentBuilder {

    private String description;
    private String htmlUrl;
    private long id;
    private String membersUrl;
    private String name;
    private String nodeId;
    private String permission;
    private GitHubWebhookTeamPrivacy privacy;
    private GitHubWebhookTeamNotificationSetting notificationSetting;
    private String repositoriesUrl;
    private String slug;
    private String url;
    private GitHubWebhookTeamType type;
    private Long organizationId;
    private Long enterpriseId;

    private GitHubWebhookTeamParentBuilder() {}

    public static GitHubWebhookTeamParentBuilder builder() {
        return new GitHubWebhookTeamParentBuilder();
    }

    public static GitHubWebhookTeamParentBuilder builder(final GitHubWebhookTeamParent from) {
        return new GitHubWebhookTeamParentBuilder()
                .description(from.description())
                .htmlUrl(from.htmlUrl())
                .id(from.id())
                .membersUrl(from.membersUrl())
                .name(from.name())
                .nodeId(from.nodeId())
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

    public GitHubWebhookTeamParentBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookTeamParentBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookTeamParentBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookTeamParentBuilder membersUrl(final String membersUrl) {
        this.membersUrl = membersUrl;
        return this;
    }

    public GitHubWebhookTeamParentBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookTeamParentBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookTeamParentBuilder permission(final String permission) {
        this.permission = permission;
        return this;
    }

    public GitHubWebhookTeamParentBuilder privacy(final GitHubWebhookTeamPrivacy privacy) {
        this.privacy = privacy;
        return this;
    }

    public GitHubWebhookTeamParentBuilder notificationSetting(final GitHubWebhookTeamNotificationSetting notificationSetting) {
        this.notificationSetting = notificationSetting;
        return this;
    }

    public GitHubWebhookTeamParentBuilder repositoriesUrl(final String repositoriesUrl) {
        this.repositoriesUrl = repositoriesUrl;
        return this;
    }

    public GitHubWebhookTeamParentBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitHubWebhookTeamParentBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookTeamParentBuilder type(final GitHubWebhookTeamType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookTeamParentBuilder organizationId(final Long organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitHubWebhookTeamParentBuilder enterpriseId(final Long enterpriseId) {
        this.enterpriseId = enterpriseId;
        return this;
    }

    public GitHubWebhookTeamParent build() {
        return new GitHubWebhookTeamParent(description, htmlUrl, id, membersUrl, name, nodeId, permission, privacy, notificationSetting, repositoriesUrl, slug, url, type, organizationId, enterpriseId);
    }
}
