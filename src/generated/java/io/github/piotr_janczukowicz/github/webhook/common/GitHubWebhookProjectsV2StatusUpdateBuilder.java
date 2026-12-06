package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.time.LocalDate;

@Generated
public final class GitHubWebhookProjectsV2StatusUpdateBuilder {

    private long id;
    private String nodeId;
    private String projectNodeId;
    private GitHubWebhookSimpleUser creator;
    private Instant createdAt;
    private Instant updatedAt;
    private GitHubWebhookProjectsV2StatusUpdateStatus status;
    private LocalDate startDate;
    private LocalDate targetDate;
    private String body;

    private GitHubWebhookProjectsV2StatusUpdateBuilder() {}

    public static GitHubWebhookProjectsV2StatusUpdateBuilder builder() {
        return new GitHubWebhookProjectsV2StatusUpdateBuilder();
    }

    public static GitHubWebhookProjectsV2StatusUpdateBuilder builder(final GitHubWebhookProjectsV2StatusUpdate from) {
        return new GitHubWebhookProjectsV2StatusUpdateBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .projectNodeId(from.projectNodeId())
                .creator(from.creator())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .status(from.status())
                .startDate(from.startDate())
                .targetDate(from.targetDate())
                .body(from.body());
    }

    public GitHubWebhookProjectsV2StatusUpdateBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookProjectsV2StatusUpdateBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookProjectsV2StatusUpdateBuilder projectNodeId(final String projectNodeId) {
        this.projectNodeId = projectNodeId;
        return this;
    }

    public GitHubWebhookProjectsV2StatusUpdateBuilder creator(final GitHubWebhookSimpleUser creator) {
        this.creator = creator;
        return this;
    }

    public GitHubWebhookProjectsV2StatusUpdateBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookProjectsV2StatusUpdateBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookProjectsV2StatusUpdateBuilder status(final GitHubWebhookProjectsV2StatusUpdateStatus status) {
        this.status = status;
        return this;
    }

    public GitHubWebhookProjectsV2StatusUpdateBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitHubWebhookProjectsV2StatusUpdateBuilder targetDate(final LocalDate targetDate) {
        this.targetDate = targetDate;
        return this;
    }

    public GitHubWebhookProjectsV2StatusUpdateBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubWebhookProjectsV2StatusUpdate build() {
        return new GitHubWebhookProjectsV2StatusUpdate(id, nodeId, projectNodeId, creator, createdAt, updatedAt, status, startDate, targetDate, body);
    }
}
