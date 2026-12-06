package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubWebhookPullRequestLabeledLabelBuilder {

    private long id;
    private String nodeId;
    private String url;
    private String name;
    private String description;
    private String color;
    private boolean isDefault;
    private Instant archivedAt;
    private GitHubWebhookSimpleUser archivedBy;

    private GitHubWebhookPullRequestLabeledLabelBuilder() {}

    public static GitHubWebhookPullRequestLabeledLabelBuilder builder() {
        return new GitHubWebhookPullRequestLabeledLabelBuilder();
    }

    public static GitHubWebhookPullRequestLabeledLabelBuilder builder(final GitHubWebhookPullRequestLabeledLabel from) {
        return new GitHubWebhookPullRequestLabeledLabelBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .url(from.url())
                .name(from.name())
                .description(from.description())
                .color(from.color())
                .isDefault(from.isDefault())
                .archivedAt(from.archivedAt())
                .archivedBy(from.archivedBy());
    }

    public GitHubWebhookPullRequestLabeledLabelBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookPullRequestLabeledLabelBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookPullRequestLabeledLabelBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookPullRequestLabeledLabelBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookPullRequestLabeledLabelBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookPullRequestLabeledLabelBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitHubWebhookPullRequestLabeledLabelBuilder isDefault(final boolean isDefault) {
        this.isDefault = isDefault;
        return this;
    }

    public GitHubWebhookPullRequestLabeledLabelBuilder archivedAt(final Instant archivedAt) {
        this.archivedAt = archivedAt;
        return this;
    }

    public GitHubWebhookPullRequestLabeledLabelBuilder archivedBy(final GitHubWebhookSimpleUser archivedBy) {
        this.archivedBy = archivedBy;
        return this;
    }

    public GitHubWebhookPullRequestLabeledLabel build() {
        return new GitHubWebhookPullRequestLabeledLabel(id, nodeId, url, name, description, color, isDefault, archivedAt, archivedBy);
    }
}
