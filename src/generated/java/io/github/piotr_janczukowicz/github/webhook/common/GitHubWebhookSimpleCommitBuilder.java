package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.OffsetDateTime;

@Generated
public final class GitHubWebhookSimpleCommitBuilder {

    private GitHubWebhookCommitter author;
    private GitHubWebhookCommitter committer;
    private String id;
    private String message;
    private OffsetDateTime timestamp;
    private String treeId;

    private GitHubWebhookSimpleCommitBuilder() {}

    public static GitHubWebhookSimpleCommitBuilder builder() {
        return new GitHubWebhookSimpleCommitBuilder();
    }

    public static GitHubWebhookSimpleCommitBuilder builder(final GitHubWebhookSimpleCommit from) {
        return new GitHubWebhookSimpleCommitBuilder()
                .author(from.author())
                .committer(from.committer())
                .id(from.id())
                .message(from.message())
                .timestamp(from.timestamp())
                .treeId(from.treeId());
    }

    public GitHubWebhookSimpleCommitBuilder author(final GitHubWebhookCommitter author) {
        this.author = author;
        return this;
    }

    public GitHubWebhookSimpleCommitBuilder committer(final GitHubWebhookCommitter committer) {
        this.committer = committer;
        return this;
    }

    public GitHubWebhookSimpleCommitBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookSimpleCommitBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubWebhookSimpleCommitBuilder timestamp(final OffsetDateTime timestamp) {
        this.timestamp = timestamp;
        return this;
    }

    public GitHubWebhookSimpleCommitBuilder treeId(final String treeId) {
        this.treeId = treeId;
        return this;
    }

    public GitHubWebhookSimpleCommit build() {
        return new GitHubWebhookSimpleCommit(author, committer, id, message, timestamp, treeId);
    }
}
