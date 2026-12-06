package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubWebhookDiscussionCategoryBuilder {

    private Instant createdAt;
    private String description;
    private String emoji;
    private long id;
    private boolean isAnswerable;
    private String name;
    private String nodeId;
    private long repositoryId;
    private String slug;
    private Instant updatedAt;

    private GitHubWebhookDiscussionCategoryBuilder() {}

    public static GitHubWebhookDiscussionCategoryBuilder builder() {
        return new GitHubWebhookDiscussionCategoryBuilder();
    }

    public static GitHubWebhookDiscussionCategoryBuilder builder(final GitHubWebhookDiscussionCategory from) {
        return new GitHubWebhookDiscussionCategoryBuilder()
                .createdAt(from.createdAt())
                .description(from.description())
                .emoji(from.emoji())
                .id(from.id())
                .isAnswerable(from.isAnswerable())
                .name(from.name())
                .nodeId(from.nodeId())
                .repositoryId(from.repositoryId())
                .slug(from.slug())
                .updatedAt(from.updatedAt());
    }

    public GitHubWebhookDiscussionCategoryBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookDiscussionCategoryBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookDiscussionCategoryBuilder emoji(final String emoji) {
        this.emoji = emoji;
        return this;
    }

    public GitHubWebhookDiscussionCategoryBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookDiscussionCategoryBuilder isAnswerable(final boolean isAnswerable) {
        this.isAnswerable = isAnswerable;
        return this;
    }

    public GitHubWebhookDiscussionCategoryBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookDiscussionCategoryBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookDiscussionCategoryBuilder repositoryId(final long repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubWebhookDiscussionCategoryBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitHubWebhookDiscussionCategoryBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookDiscussionCategory build() {
        return new GitHubWebhookDiscussionCategory(createdAt, description, emoji, id, isAnswerable, name, nodeId, repositoryId, slug, updatedAt);
    }
}
