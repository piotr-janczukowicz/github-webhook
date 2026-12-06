package io.github.piotr_janczukowicz.github.webhook.label;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.time.Instant;

@Generated
public final class GitHubWebhookArchivedLabelBuilder {

    private String color;
    private boolean isDefault;
    private String description;
    private Instant archivedAt;
    private GitHubWebhookSimpleUser archivedBy;
    private long id;
    private String name;
    private String nodeId;
    private String url;

    private GitHubWebhookArchivedLabelBuilder() {}

    public static GitHubWebhookArchivedLabelBuilder builder() {
        return new GitHubWebhookArchivedLabelBuilder();
    }

    public static GitHubWebhookArchivedLabelBuilder builder(final GitHubWebhookArchivedLabel from) {
        return new GitHubWebhookArchivedLabelBuilder()
                .color(from.color())
                .isDefault(from.isDefault())
                .description(from.description())
                .archivedAt(from.archivedAt())
                .archivedBy(from.archivedBy())
                .id(from.id())
                .name(from.name())
                .nodeId(from.nodeId())
                .url(from.url());
    }

    public GitHubWebhookArchivedLabelBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitHubWebhookArchivedLabelBuilder isDefault(final boolean isDefault) {
        this.isDefault = isDefault;
        return this;
    }

    public GitHubWebhookArchivedLabelBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookArchivedLabelBuilder archivedAt(final Instant archivedAt) {
        this.archivedAt = archivedAt;
        return this;
    }

    public GitHubWebhookArchivedLabelBuilder archivedBy(final GitHubWebhookSimpleUser archivedBy) {
        this.archivedBy = archivedBy;
        return this;
    }

    public GitHubWebhookArchivedLabelBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookArchivedLabelBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookArchivedLabelBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookArchivedLabelBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookArchivedLabel build() {
        return new GitHubWebhookArchivedLabel(color, isDefault, description, archivedAt, archivedBy, id, name, nodeId, url);
    }
}
