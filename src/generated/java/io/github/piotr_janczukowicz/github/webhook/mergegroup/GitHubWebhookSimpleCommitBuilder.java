package io.github.piotr_janczukowicz.github.webhook.mergegroup;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.OffsetDateTime;

@Generated
public final class GitHubWebhookSimpleCommitBuilder {

    private String id;
    private String treeId;
    private String message;
    private OffsetDateTime timestamp;
    private GitHubWebhookSimpleCommitAuthor author;
    private GitHubWebhookSimpleCommitAuthor committer;

    private GitHubWebhookSimpleCommitBuilder() {}

    public static GitHubWebhookSimpleCommitBuilder builder() {
        return new GitHubWebhookSimpleCommitBuilder();
    }

    public static GitHubWebhookSimpleCommitBuilder builder(final GitHubWebhookSimpleCommit from) {
        return new GitHubWebhookSimpleCommitBuilder()
                .id(from.id())
                .treeId(from.treeId())
                .message(from.message())
                .timestamp(from.timestamp())
                .author(from.author())
                .committer(from.committer());
    }

    public GitHubWebhookSimpleCommitBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookSimpleCommitBuilder treeId(final String treeId) {
        this.treeId = treeId;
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

    public GitHubWebhookSimpleCommitBuilder author(final GitHubWebhookSimpleCommitAuthor author) {
        this.author = author;
        return this;
    }

    public GitHubWebhookSimpleCommitBuilder committer(final GitHubWebhookSimpleCommitAuthor committer) {
        this.committer = committer;
        return this;
    }

    public GitHubWebhookSimpleCommit build() {
        return new GitHubWebhookSimpleCommit(id, treeId, message, timestamp, author, committer);
    }
}
