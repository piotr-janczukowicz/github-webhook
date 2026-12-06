package io.github.piotr_janczukowicz.github.webhook.projectsv2item;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.time.Instant;

@Generated
public final class GitHubWebhookProjectsV2ItemBuilder {

    private long id;
    private String nodeId;
    private String projectNodeId;
    private String contentNodeId;
    private GitHubWebhookProjectsV2ItemContentType contentType;
    private GitHubWebhookSimpleUser creator;
    private Instant createdAt;
    private Instant updatedAt;
    private Instant archivedAt;

    private GitHubWebhookProjectsV2ItemBuilder() {}

    public static GitHubWebhookProjectsV2ItemBuilder builder() {
        return new GitHubWebhookProjectsV2ItemBuilder();
    }

    public static GitHubWebhookProjectsV2ItemBuilder builder(final GitHubWebhookProjectsV2Item from) {
        return new GitHubWebhookProjectsV2ItemBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .projectNodeId(from.projectNodeId())
                .contentNodeId(from.contentNodeId())
                .contentType(from.contentType())
                .creator(from.creator())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .archivedAt(from.archivedAt());
    }

    public GitHubWebhookProjectsV2ItemBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookProjectsV2ItemBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookProjectsV2ItemBuilder projectNodeId(final String projectNodeId) {
        this.projectNodeId = projectNodeId;
        return this;
    }

    public GitHubWebhookProjectsV2ItemBuilder contentNodeId(final String contentNodeId) {
        this.contentNodeId = contentNodeId;
        return this;
    }

    public GitHubWebhookProjectsV2ItemBuilder contentType(final GitHubWebhookProjectsV2ItemContentType contentType) {
        this.contentType = contentType;
        return this;
    }

    public GitHubWebhookProjectsV2ItemBuilder creator(final GitHubWebhookSimpleUser creator) {
        this.creator = creator;
        return this;
    }

    public GitHubWebhookProjectsV2ItemBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookProjectsV2ItemBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookProjectsV2ItemBuilder archivedAt(final Instant archivedAt) {
        this.archivedAt = archivedAt;
        return this;
    }

    public GitHubWebhookProjectsV2Item build() {
        return new GitHubWebhookProjectsV2Item(id, nodeId, projectNodeId, contentNodeId, contentType, creator, createdAt, updatedAt, archivedAt);
    }
}
