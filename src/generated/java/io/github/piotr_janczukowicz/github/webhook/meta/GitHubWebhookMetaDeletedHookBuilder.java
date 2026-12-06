package io.github.piotr_janczukowicz.github.webhook.meta;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubWebhookMetaDeletedHookBuilder {

    private boolean active;
    private GitHubWebhookMetaDeletedHookConfig config;
    private Instant createdAt;
    private List<GitHubWebhookMetaDeletedHookEvent> events;
    private long id;
    private String name;
    private String type;
    private Instant updatedAt;

    private GitHubWebhookMetaDeletedHookBuilder() {}

    public static GitHubWebhookMetaDeletedHookBuilder builder() {
        return new GitHubWebhookMetaDeletedHookBuilder();
    }

    public static GitHubWebhookMetaDeletedHookBuilder builder(final GitHubWebhookMetaDeletedHook from) {
        return new GitHubWebhookMetaDeletedHookBuilder()
                .active(from.active())
                .config(from.config())
                .createdAt(from.createdAt())
                .events(from.events())
                .id(from.id())
                .name(from.name())
                .type(from.type())
                .updatedAt(from.updatedAt());
    }

    public GitHubWebhookMetaDeletedHookBuilder active(final boolean active) {
        this.active = active;
        return this;
    }

    public GitHubWebhookMetaDeletedHookBuilder config(final GitHubWebhookMetaDeletedHookConfig config) {
        this.config = config;
        return this;
    }

    public GitHubWebhookMetaDeletedHookBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookMetaDeletedHookBuilder events(final List<GitHubWebhookMetaDeletedHookEvent> events) {
        this.events = events;
        return this;
    }

    public GitHubWebhookMetaDeletedHookBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookMetaDeletedHookBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookMetaDeletedHookBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookMetaDeletedHookBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookMetaDeletedHook build() {
        return new GitHubWebhookMetaDeletedHook(active, config, createdAt, events, id, name, type, updatedAt);
    }
}
