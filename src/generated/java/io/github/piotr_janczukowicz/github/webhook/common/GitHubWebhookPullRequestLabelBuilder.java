package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookPullRequestLabelBuilder {

    private long id;
    private String nodeId;
    private String url;
    private String name;
    private String description;
    private String color;
    private boolean isDefault;
    private GitHubWebhookSimpleUser archivedBy;

    private GitHubWebhookPullRequestLabelBuilder() {}

    public static GitHubWebhookPullRequestLabelBuilder builder() {
        return new GitHubWebhookPullRequestLabelBuilder();
    }

    public static GitHubWebhookPullRequestLabelBuilder builder(final GitHubWebhookPullRequestLabel from) {
        return new GitHubWebhookPullRequestLabelBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .url(from.url())
                .name(from.name())
                .description(from.description())
                .color(from.color())
                .isDefault(from.isDefault())
                .archivedBy(from.archivedBy());
    }

    public GitHubWebhookPullRequestLabelBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookPullRequestLabelBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookPullRequestLabelBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookPullRequestLabelBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookPullRequestLabelBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookPullRequestLabelBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitHubWebhookPullRequestLabelBuilder isDefault(final boolean isDefault) {
        this.isDefault = isDefault;
        return this;
    }

    public GitHubWebhookPullRequestLabelBuilder archivedBy(final GitHubWebhookSimpleUser archivedBy) {
        this.archivedBy = archivedBy;
        return this;
    }

    public GitHubWebhookPullRequestLabel build() {
        return new GitHubWebhookPullRequestLabel(id, nodeId, url, name, description, color, isDefault, archivedBy);
    }
}
