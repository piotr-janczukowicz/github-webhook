package io.github.piotr_janczukowicz.github.webhook.status;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookStatusBranchCommitBuilder {

    private String sha;
    private String url;

    private GitHubWebhookStatusBranchCommitBuilder() {}

    public static GitHubWebhookStatusBranchCommitBuilder builder() {
        return new GitHubWebhookStatusBranchCommitBuilder();
    }

    public static GitHubWebhookStatusBranchCommitBuilder builder(final GitHubWebhookStatusBranchCommit from) {
        return new GitHubWebhookStatusBranchCommitBuilder()
                .sha(from.sha())
                .url(from.url());
    }

    public GitHubWebhookStatusBranchCommitBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubWebhookStatusBranchCommitBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookStatusBranchCommit build() {
        return new GitHubWebhookStatusBranchCommit(sha, url);
    }
}
