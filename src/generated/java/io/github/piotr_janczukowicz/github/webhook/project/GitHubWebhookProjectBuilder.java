package io.github.piotr_janczukowicz.github.webhook.project;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMilestoneState;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;

@Generated
public final class GitHubWebhookProjectBuilder {

    private String body;
    private String columnsUrl;
    private Instant createdAt;
    private GitHubWebhookUser creator;
    private String htmlUrl;
    private long id;
    private String name;
    private String nodeId;
    private int number;
    private String ownerUrl;
    private GitHubWebhookMilestoneState state;
    private Instant updatedAt;
    private String url;

    private GitHubWebhookProjectBuilder() {}

    public static GitHubWebhookProjectBuilder builder() {
        return new GitHubWebhookProjectBuilder();
    }

    public static GitHubWebhookProjectBuilder builder(final GitHubWebhookProject from) {
        return new GitHubWebhookProjectBuilder()
                .body(from.body())
                .columnsUrl(from.columnsUrl())
                .createdAt(from.createdAt())
                .creator(from.creator())
                .htmlUrl(from.htmlUrl())
                .id(from.id())
                .name(from.name())
                .nodeId(from.nodeId())
                .number(from.number())
                .ownerUrl(from.ownerUrl())
                .state(from.state())
                .updatedAt(from.updatedAt())
                .url(from.url());
    }

    public GitHubWebhookProjectBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubWebhookProjectBuilder columnsUrl(final String columnsUrl) {
        this.columnsUrl = columnsUrl;
        return this;
    }

    public GitHubWebhookProjectBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookProjectBuilder creator(final GitHubWebhookUser creator) {
        this.creator = creator;
        return this;
    }

    public GitHubWebhookProjectBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookProjectBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookProjectBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookProjectBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookProjectBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookProjectBuilder ownerUrl(final String ownerUrl) {
        this.ownerUrl = ownerUrl;
        return this;
    }

    public GitHubWebhookProjectBuilder state(final GitHubWebhookMilestoneState state) {
        this.state = state;
        return this;
    }

    public GitHubWebhookProjectBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookProjectBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookProject build() {
        return new GitHubWebhookProject(body, columnsUrl, createdAt, creator, htmlUrl, id, name, nodeId, number, ownerUrl, state, updatedAt, url);
    }
}
