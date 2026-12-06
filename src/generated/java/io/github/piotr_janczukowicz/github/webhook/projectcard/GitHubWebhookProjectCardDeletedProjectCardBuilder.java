package io.github.piotr_janczukowicz.github.webhook.projectcard;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAssignee;
import java.time.Instant;

@Generated
public final class GitHubWebhookProjectCardDeletedProjectCardBuilder {

    private Long afterId;
    private boolean archived;
    private Long columnId;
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

    private GitHubWebhookProjectCardDeletedProjectCardBuilder() {}

    public static GitHubWebhookProjectCardDeletedProjectCardBuilder builder() {
        return new GitHubWebhookProjectCardDeletedProjectCardBuilder();
    }

    public static GitHubWebhookProjectCardDeletedProjectCardBuilder builder(final GitHubWebhookProjectCardDeletedProjectCard from) {
        return new GitHubWebhookProjectCardDeletedProjectCardBuilder()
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

    public GitHubWebhookProjectCardDeletedProjectCardBuilder afterId(final Long afterId) {
        this.afterId = afterId;
        return this;
    }

    public GitHubWebhookProjectCardDeletedProjectCardBuilder archived(final boolean archived) {
        this.archived = archived;
        return this;
    }

    public GitHubWebhookProjectCardDeletedProjectCardBuilder columnId(final Long columnId) {
        this.columnId = columnId;
        return this;
    }

    public GitHubWebhookProjectCardDeletedProjectCardBuilder columnUrl(final String columnUrl) {
        this.columnUrl = columnUrl;
        return this;
    }

    public GitHubWebhookProjectCardDeletedProjectCardBuilder contentUrl(final String contentUrl) {
        this.contentUrl = contentUrl;
        return this;
    }

    public GitHubWebhookProjectCardDeletedProjectCardBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookProjectCardDeletedProjectCardBuilder creator(final GitHubWebhookIssueAssignee creator) {
        this.creator = creator;
        return this;
    }

    public GitHubWebhookProjectCardDeletedProjectCardBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookProjectCardDeletedProjectCardBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookProjectCardDeletedProjectCardBuilder note(final String note) {
        this.note = note;
        return this;
    }

    public GitHubWebhookProjectCardDeletedProjectCardBuilder projectUrl(final String projectUrl) {
        this.projectUrl = projectUrl;
        return this;
    }

    public GitHubWebhookProjectCardDeletedProjectCardBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookProjectCardDeletedProjectCardBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookProjectCardDeletedProjectCard build() {
        return new GitHubWebhookProjectCardDeletedProjectCard(afterId, archived, columnId, columnUrl, contentUrl, createdAt, creator, id, nodeId, note, projectUrl, updatedAt, url);
    }
}
