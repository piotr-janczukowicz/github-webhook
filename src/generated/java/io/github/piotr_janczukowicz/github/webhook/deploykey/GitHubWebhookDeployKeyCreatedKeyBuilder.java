package io.github.piotr_janczukowicz.github.webhook.deploykey;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubWebhookDeployKeyCreatedKeyBuilder {

    private String addedBy;
    private Instant createdAt;
    private long id;
    private String key;
    private Instant lastUsed;
    private boolean readOnly;
    private String title;
    private String url;
    private boolean verified;
    private Boolean enabled;

    private GitHubWebhookDeployKeyCreatedKeyBuilder() {}

    public static GitHubWebhookDeployKeyCreatedKeyBuilder builder() {
        return new GitHubWebhookDeployKeyCreatedKeyBuilder();
    }

    public static GitHubWebhookDeployKeyCreatedKeyBuilder builder(final GitHubWebhookDeployKeyCreatedKey from) {
        return new GitHubWebhookDeployKeyCreatedKeyBuilder()
                .addedBy(from.addedBy())
                .createdAt(from.createdAt())
                .id(from.id())
                .key(from.key())
                .lastUsed(from.lastUsed())
                .readOnly(from.readOnly())
                .title(from.title())
                .url(from.url())
                .verified(from.verified())
                .enabled(from.enabled());
    }

    public GitHubWebhookDeployKeyCreatedKeyBuilder addedBy(final String addedBy) {
        this.addedBy = addedBy;
        return this;
    }

    public GitHubWebhookDeployKeyCreatedKeyBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookDeployKeyCreatedKeyBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookDeployKeyCreatedKeyBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitHubWebhookDeployKeyCreatedKeyBuilder lastUsed(final Instant lastUsed) {
        this.lastUsed = lastUsed;
        return this;
    }

    public GitHubWebhookDeployKeyCreatedKeyBuilder readOnly(final boolean readOnly) {
        this.readOnly = readOnly;
        return this;
    }

    public GitHubWebhookDeployKeyCreatedKeyBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubWebhookDeployKeyCreatedKeyBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookDeployKeyCreatedKeyBuilder verified(final boolean verified) {
        this.verified = verified;
        return this;
    }

    public GitHubWebhookDeployKeyCreatedKeyBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitHubWebhookDeployKeyCreatedKey build() {
        return new GitHubWebhookDeployKeyCreatedKey(addedBy, createdAt, id, key, lastUsed, readOnly, title, url, verified, enabled);
    }
}
