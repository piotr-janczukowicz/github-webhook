package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookLabelBuilder {

    private String color;
    private boolean isDefault;
    private String description;
    private long id;
    private String name;
    private String nodeId;
    private String url;

    private GitHubWebhookLabelBuilder() {}

    public static GitHubWebhookLabelBuilder builder() {
        return new GitHubWebhookLabelBuilder();
    }

    public static GitHubWebhookLabelBuilder builder(final GitHubWebhookLabel from) {
        return new GitHubWebhookLabelBuilder()
                .color(from.color())
                .isDefault(from.isDefault())
                .description(from.description())
                .id(from.id())
                .name(from.name())
                .nodeId(from.nodeId())
                .url(from.url());
    }

    public GitHubWebhookLabelBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitHubWebhookLabelBuilder isDefault(final boolean isDefault) {
        this.isDefault = isDefault;
        return this;
    }

    public GitHubWebhookLabelBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookLabelBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookLabelBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookLabelBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookLabelBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookLabel build() {
        return new GitHubWebhookLabel(color, isDefault, description, id, name, nodeId, url);
    }
}
