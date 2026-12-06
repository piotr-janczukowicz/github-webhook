package io.github.piotr_janczukowicz.github.webhook.projectcard;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAssignee;
import java.time.Instant;

@Generated
public final class GitHubWebhookProjectCardMovedProjectCardBuilder {

    private Long afterId;
    private boolean archived;
    private long columnId;
    private String columnUrl;
    private String contentUrl;
    private Instant createdAt;
    private GitHubWebhookIssueAssignee creator;
    private long id;
    private String nodeId;
    private String note;
    private String projectUrl;
    private Instant updatedAt;
    private String url;

    private GitHubWebhookProjectCardMovedProjectCardBuilder() {}

    public static GitHubWebhookProjectCardMovedProjectCardBuilder builder() {
        return new GitHubWebhookProjectCardMovedProjectCardBuilder();
    }

    public static GitHubWebhookProjectCardMovedProjectCardBuilder builder(final GitHubWebhookProjectCardMovedProjectCard from) {
        return new GitHubWebhookProjectCardMovedProjectCardBuilder()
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

    public GitHubWebhookProjectCardMovedProjectCardBuilder afterId(final Long afterId) {
        this.afterId = afterId;
        return this;
    }

    public GitHubWebhookProjectCardMovedProjectCardBuilder archived(final boolean archived) {
        this.archived = archived;
        return this;
    }

    public GitHubWebhookProjectCardMovedProjectCardBuilder columnId(final long columnId) {
        this.columnId = columnId;
        return this;
    }

    public GitHubWebhookProjectCardMovedProjectCardBuilder columnUrl(final String columnUrl) {
        this.columnUrl = columnUrl;
        return this;
    }

    public GitHubWebhookProjectCardMovedProjectCardBuilder contentUrl(final String contentUrl) {
        this.contentUrl = contentUrl;
        return this;
    }

    public GitHubWebhookProjectCardMovedProjectCardBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookProjectCardMovedProjectCardBuilder creator(final GitHubWebhookIssueAssignee creator) {
        this.creator = creator;
        return this;
    }

    public GitHubWebhookProjectCardMovedProjectCardBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookProjectCardMovedProjectCardBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookProjectCardMovedProjectCardBuilder note(final String note) {
        this.note = note;
        return this;
    }

    public GitHubWebhookProjectCardMovedProjectCardBuilder projectUrl(final String projectUrl) {
        this.projectUrl = projectUrl;
        return this;
    }

    public GitHubWebhookProjectCardMovedProjectCardBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookProjectCardMovedProjectCardBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookProjectCardMovedProjectCard build() {
        return new GitHubWebhookProjectCardMovedProjectCard(afterId, archived, columnId, columnUrl, contentUrl, createdAt, creator, id, nodeId, note, projectUrl, updatedAt, url);
    }
}
