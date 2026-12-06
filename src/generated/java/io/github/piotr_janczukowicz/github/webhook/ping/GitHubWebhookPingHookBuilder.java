package io.github.piotr_janczukowicz.github.webhook.ping;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubWebhookPingHookBuilder {

    private boolean active;
    private Long appId;
    private GitHubWebhookPingHookConfig config;
    private Instant createdAt;
    private String deliveriesUrl;
    private List<String> events;
    private long id;
    private GitHubWebhookHookResponse lastResponse;
    private GitHubWebhookPingHookName name;
    private String pingUrl;
    private String testUrl;
    private String type;
    private Instant updatedAt;
    private String url;

    private GitHubWebhookPingHookBuilder() {}

    public static GitHubWebhookPingHookBuilder builder() {
        return new GitHubWebhookPingHookBuilder();
    }

    public static GitHubWebhookPingHookBuilder builder(final GitHubWebhookPingHook from) {
        return new GitHubWebhookPingHookBuilder()
                .active(from.active())
                .appId(from.appId())
                .config(from.config())
                .createdAt(from.createdAt())
                .deliveriesUrl(from.deliveriesUrl())
                .events(from.events())
                .id(from.id())
                .lastResponse(from.lastResponse())
                .name(from.name())
                .pingUrl(from.pingUrl())
                .testUrl(from.testUrl())
                .type(from.type())
                .updatedAt(from.updatedAt())
                .url(from.url());
    }

    public GitHubWebhookPingHookBuilder active(final boolean active) {
        this.active = active;
        return this;
    }

    public GitHubWebhookPingHookBuilder appId(final Long appId) {
        this.appId = appId;
        return this;
    }

    public GitHubWebhookPingHookBuilder config(final GitHubWebhookPingHookConfig config) {
        this.config = config;
        return this;
    }

    public GitHubWebhookPingHookBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookPingHookBuilder deliveriesUrl(final String deliveriesUrl) {
        this.deliveriesUrl = deliveriesUrl;
        return this;
    }

    public GitHubWebhookPingHookBuilder events(final List<String> events) {
        this.events = events;
        return this;
    }

    public GitHubWebhookPingHookBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookPingHookBuilder lastResponse(final GitHubWebhookHookResponse lastResponse) {
        this.lastResponse = lastResponse;
        return this;
    }

    public GitHubWebhookPingHookBuilder name(final GitHubWebhookPingHookName name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookPingHookBuilder pingUrl(final String pingUrl) {
        this.pingUrl = pingUrl;
        return this;
    }

    public GitHubWebhookPingHookBuilder testUrl(final String testUrl) {
        this.testUrl = testUrl;
        return this;
    }

    public GitHubWebhookPingHookBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookPingHookBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookPingHookBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookPingHook build() {
        return new GitHubWebhookPingHook(active, appId, config, createdAt, deliveriesUrl, events, id, lastResponse, name, pingUrl, testUrl, type, updatedAt, url);
    }
}
