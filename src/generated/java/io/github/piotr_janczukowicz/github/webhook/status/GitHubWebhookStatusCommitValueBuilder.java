package io.github.piotr_janczukowicz.github.webhook.status;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookStatusCommitValueBuilder {

    private GitHubWebhookCommitter author;
    private int commentCount;
    private GitHubWebhookCommitter committer;
    private String message;
    private GitHubWebhookStatusCommitValueTree tree;
    private String url;
    private GitHubWebhookStatusCommitValueVerification verification;

    private GitHubWebhookStatusCommitValueBuilder() {}

    public static GitHubWebhookStatusCommitValueBuilder builder() {
        return new GitHubWebhookStatusCommitValueBuilder();
    }

    public static GitHubWebhookStatusCommitValueBuilder builder(final GitHubWebhookStatusCommitValue from) {
        return new GitHubWebhookStatusCommitValueBuilder()
                .author(from.author())
                .commentCount(from.commentCount())
                .committer(from.committer())
                .message(from.message())
                .tree(from.tree())
                .url(from.url())
                .verification(from.verification());
    }

    public GitHubWebhookStatusCommitValueBuilder author(final GitHubWebhookCommitter author) {
        this.author = author;
        return this;
    }

    public GitHubWebhookStatusCommitValueBuilder commentCount(final int commentCount) {
        this.commentCount = commentCount;
        return this;
    }

    public GitHubWebhookStatusCommitValueBuilder committer(final GitHubWebhookCommitter committer) {
        this.committer = committer;
        return this;
    }

    public GitHubWebhookStatusCommitValueBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubWebhookStatusCommitValueBuilder tree(final GitHubWebhookStatusCommitValueTree tree) {
        this.tree = tree;
        return this;
    }

    public GitHubWebhookStatusCommitValueBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookStatusCommitValueBuilder verification(final GitHubWebhookStatusCommitValueVerification verification) {
        this.verification = verification;
        return this;
    }

    public GitHubWebhookStatusCommitValue build() {
        return new GitHubWebhookStatusCommitValue(author, commentCount, committer, message, tree, url, verification);
    }
}
