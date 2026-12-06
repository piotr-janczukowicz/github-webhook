package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubWebhookWorkflowBuilder {

    private String badgeUrl;
    private Instant createdAt;
    private String htmlUrl;
    private long id;
    private String name;
    private String nodeId;
    private String path;
    private String state;
    private Instant updatedAt;
    private String url;

    private GitHubWebhookWorkflowBuilder() {}

    public static GitHubWebhookWorkflowBuilder builder() {
        return new GitHubWebhookWorkflowBuilder();
    }

    public static GitHubWebhookWorkflowBuilder builder(final GitHubWebhookWorkflow from) {
        return new GitHubWebhookWorkflowBuilder()
                .badgeUrl(from.badgeUrl())
                .createdAt(from.createdAt())
                .htmlUrl(from.htmlUrl())
                .id(from.id())
                .name(from.name())
                .nodeId(from.nodeId())
                .path(from.path())
                .state(from.state())
                .updatedAt(from.updatedAt())
                .url(from.url());
    }

    public GitHubWebhookWorkflowBuilder badgeUrl(final String badgeUrl) {
        this.badgeUrl = badgeUrl;
        return this;
    }

    public GitHubWebhookWorkflowBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookWorkflowBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookWorkflowBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookWorkflowBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookWorkflowBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookWorkflowBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubWebhookWorkflowBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitHubWebhookWorkflowBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookWorkflowBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookWorkflow build() {
        return new GitHubWebhookWorkflow(badgeUrl, createdAt, htmlUrl, id, name, nodeId, path, state, updatedAt, url);
    }
}
