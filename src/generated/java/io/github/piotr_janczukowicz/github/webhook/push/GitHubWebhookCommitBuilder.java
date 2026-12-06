package io.github.piotr_janczukowicz.github.webhook.push;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCommitter;
import java.time.OffsetDateTime;
import java.util.List;

@Generated
public final class GitHubWebhookCommitBuilder {

    private List<String> added;
    private GitHubWebhookCommitter author;
    private GitHubWebhookCommitter committer;
    private boolean distinct;
    private String id;
    private String message;
    private List<String> modified;
    private List<String> removed;
    private OffsetDateTime timestamp;
    private String treeId;
    private String url;

    private GitHubWebhookCommitBuilder() {}

    public static GitHubWebhookCommitBuilder builder() {
        return new GitHubWebhookCommitBuilder();
    }

    public static GitHubWebhookCommitBuilder builder(final GitHubWebhookCommit from) {
        return new GitHubWebhookCommitBuilder()
                .added(from.added())
                .author(from.author())
                .committer(from.committer())
                .distinct(from.distinct())
                .id(from.id())
                .message(from.message())
                .modified(from.modified())
                .removed(from.removed())
                .timestamp(from.timestamp())
                .treeId(from.treeId())
                .url(from.url());
    }

    public GitHubWebhookCommitBuilder added(final List<String> added) {
        this.added = added;
        return this;
    }

    public GitHubWebhookCommitBuilder author(final GitHubWebhookCommitter author) {
        this.author = author;
        return this;
    }

    public GitHubWebhookCommitBuilder committer(final GitHubWebhookCommitter committer) {
        this.committer = committer;
        return this;
    }

    public GitHubWebhookCommitBuilder distinct(final boolean distinct) {
        this.distinct = distinct;
        return this;
    }

    public GitHubWebhookCommitBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookCommitBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubWebhookCommitBuilder modified(final List<String> modified) {
        this.modified = modified;
        return this;
    }

    public GitHubWebhookCommitBuilder removed(final List<String> removed) {
        this.removed = removed;
        return this;
    }

    public GitHubWebhookCommitBuilder timestamp(final OffsetDateTime timestamp) {
        this.timestamp = timestamp;
        return this;
    }

    public GitHubWebhookCommitBuilder treeId(final String treeId) {
        this.treeId = treeId;
        return this;
    }

    public GitHubWebhookCommitBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookCommit build() {
        return new GitHubWebhookCommit(added, author, committer, distinct, id, message, modified, removed, timestamp, treeId, url);
    }
}
