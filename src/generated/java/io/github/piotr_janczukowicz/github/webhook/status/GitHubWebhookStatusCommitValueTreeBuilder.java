package io.github.piotr_janczukowicz.github.webhook.status;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookStatusCommitValueTreeBuilder {

    private String sha;
    private String url;

    private GitHubWebhookStatusCommitValueTreeBuilder() {}

    public static GitHubWebhookStatusCommitValueTreeBuilder builder() {
        return new GitHubWebhookStatusCommitValueTreeBuilder();
    }

    public static GitHubWebhookStatusCommitValueTreeBuilder builder(final GitHubWebhookStatusCommitValueTree from) {
        return new GitHubWebhookStatusCommitValueTreeBuilder()
                .sha(from.sha())
                .url(from.url());
    }

    public GitHubWebhookStatusCommitValueTreeBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubWebhookStatusCommitValueTreeBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookStatusCommitValueTree build() {
        return new GitHubWebhookStatusCommitValueTree(sha, url);
    }
}
