package io.github.piotr_janczukowicz.github.webhook.projectcard;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;

@Generated
public final class GitHubWebhookProjectCardBuilder {

    private Long afterId;
    private boolean archived;
    private long columnId;
    private String columnUrl;
    private String contentUrl;
    private Instant createdAt;
    private GitHubWebhookUser creator;
    private long id;
    private String nodeId;
    private String note;
    private String projectUrl;
    private Instant updatedAt;
    private String url;

    private GitHubWebhookProjectCardBuilder() {}

    public static GitHubWebhookProjectCardBuilder builder() {
        return new GitHubWebhookProjectCardBuilder();
    }

    public static GitHubWebhookProjectCardBuilder builder(final GitHubWebhookProjectCard from) {
        return new GitHubWebhookProjectCardBuilder()
                .afterId(from.afterId())
                .archived(from.archived())
                .columnId(from.columnId())
                .columnUrl(from.columnUrl())
                .contentUrl(from.contentUrl())
                .createdAt(from.createdAt())
                .creator(from.creator())
                .id(from.id())
                .nodeId(from.nodeId())
                .note(from.note())
                .projectUrl(from.projectUrl())
                .updatedAt(from.updatedAt())
                .url(from.url());
    }

    public GitHubWebhookProjectCardBuilder afterId(final Long afterId) {
        this.afterId = afterId;
        return this;
    }

    public GitHubWebhookProjectCardBuilder archived(final boolean archived) {
        this.archived = archived;
        return this;
    }

    public GitHubWebhookProjectCardBuilder columnId(final long columnId) {
        this.columnId = columnId;
        return this;
    }

    public GitHubWebhookProjectCardBuilder columnUrl(final String columnUrl) {
        this.columnUrl = columnUrl;
        return this;
    }

    public GitHubWebhookProjectCardBuilder contentUrl(final String contentUrl) {
        this.contentUrl = contentUrl;
        return this;
    }

    public GitHubWebhookProjectCardBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookProjectCardBuilder creator(final GitHubWebhookUser creator) {
        this.creator = creator;
        return this;
    }

    public GitHubWebhookProjectCardBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookProjectCardBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookProjectCardBuilder note(final String note) {
        this.note = note;
        return this;
    }

    public GitHubWebhookProjectCardBuilder projectUrl(final String projectUrl) {
        this.projectUrl = projectUrl;
        return this;
    }

    public GitHubWebhookProjectCardBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookProjectCardBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookProjectCard build() {
        return new GitHubWebhookProjectCard(afterId, archived, columnId, columnUrl, contentUrl, createdAt, creator, id, nodeId, note, projectUrl, updatedAt, url);
    }
}
