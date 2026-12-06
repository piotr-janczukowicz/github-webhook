package io.github.piotr_janczukowicz.github.webhook.projectcolumn;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubWebhookProjectColumnBuilder {

    private Long afterId;
    private String cardsUrl;
    private Instant createdAt;
    private long id;
    private String name;
    private String nodeId;
    private String projectUrl;
    private Instant updatedAt;
    private String url;

    private GitHubWebhookProjectColumnBuilder() {}

    public static GitHubWebhookProjectColumnBuilder builder() {
        return new GitHubWebhookProjectColumnBuilder();
    }

    public static GitHubWebhookProjectColumnBuilder builder(final GitHubWebhookProjectColumn from) {
        return new GitHubWebhookProjectColumnBuilder()
                .afterId(from.afterId())
                .cardsUrl(from.cardsUrl())
                .createdAt(from.createdAt())
                .id(from.id())
                .name(from.name())
                .nodeId(from.nodeId())
                .projectUrl(from.projectUrl())
                .updatedAt(from.updatedAt())
                .url(from.url());
    }

    public GitHubWebhookProjectColumnBuilder afterId(final Long afterId) {
        this.afterId = afterId;
        return this;
    }

    public GitHubWebhookProjectColumnBuilder cardsUrl(final String cardsUrl) {
        this.cardsUrl = cardsUrl;
        return this;
    }

    public GitHubWebhookProjectColumnBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookProjectColumnBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookProjectColumnBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookProjectColumnBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookProjectColumnBuilder projectUrl(final String projectUrl) {
        this.projectUrl = projectUrl;
        return this;
    }

    public GitHubWebhookProjectColumnBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookProjectColumnBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookProjectColumn build() {
        return new GitHubWebhookProjectColumn(afterId, cardsUrl, createdAt, id, name, nodeId, projectUrl, updatedAt, url);
    }
}
