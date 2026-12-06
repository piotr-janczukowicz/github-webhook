package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubWebhookIssueTypeBuilder {

    private long id;
    private String nodeId;
    private String name;
    private String description;
    private GitHubWebhookIssueTypeColor color;
    private Instant createdAt;
    private Instant updatedAt;
    private Boolean isEnabled;

    private GitHubWebhookIssueTypeBuilder() {}

    public static GitHubWebhookIssueTypeBuilder builder() {
        return new GitHubWebhookIssueTypeBuilder();
    }

    public static GitHubWebhookIssueTypeBuilder builder(final GitHubWebhookIssueType from) {
        return new GitHubWebhookIssueTypeBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .name(from.name())
                .description(from.description())
                .color(from.color())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .isEnabled(from.isEnabled());
    }

    public GitHubWebhookIssueTypeBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookIssueTypeBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookIssueTypeBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookIssueTypeBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookIssueTypeBuilder color(final GitHubWebhookIssueTypeColor color) {
        this.color = color;
        return this;
    }

    public GitHubWebhookIssueTypeBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookIssueTypeBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookIssueTypeBuilder isEnabled(final Boolean isEnabled) {
        this.isEnabled = isEnabled;
        return this;
    }

    public GitHubWebhookIssueType build() {
        return new GitHubWebhookIssueType(id, nodeId, name, description, color, createdAt, updatedAt, isEnabled);
    }
}
