package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookIssueLabelBuilder {

    private Long id;
    private String nodeId;
    private String url;
    private String name;
    private String description;
    private String color;
    private Boolean isDefault;
    private GitHubWebhookSimpleUser archivedBy;

    private GitHubWebhookIssueLabelBuilder() {}

    public static GitHubWebhookIssueLabelBuilder builder() {
        return new GitHubWebhookIssueLabelBuilder();
    }

    public static GitHubWebhookIssueLabelBuilder builder(final GitHubWebhookIssueLabel from) {
        return new GitHubWebhookIssueLabelBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .url(from.url())
                .name(from.name())
                .description(from.description())
                .color(from.color())
                .isDefault(from.isDefault())
                .archivedBy(from.archivedBy());
    }

    public GitHubWebhookIssueLabelBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookIssueLabelBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookIssueLabelBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookIssueLabelBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookIssueLabelBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookIssueLabelBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitHubWebhookIssueLabelBuilder isDefault(final Boolean isDefault) {
        this.isDefault = isDefault;
        return this;
    }

    public GitHubWebhookIssueLabelBuilder archivedBy(final GitHubWebhookSimpleUser archivedBy) {
        this.archivedBy = archivedBy;
        return this;
    }

    public GitHubWebhookIssueLabel build() {
        return new GitHubWebhookIssueLabel(id, nodeId, url, name, description, color, isDefault, archivedBy);
    }
}
