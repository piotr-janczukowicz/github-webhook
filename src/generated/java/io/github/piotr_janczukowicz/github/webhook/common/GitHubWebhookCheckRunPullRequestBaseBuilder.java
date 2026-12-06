package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookCheckRunPullRequestBaseBuilder {

    private String ref;
    private String sha;
    private GitHubWebhookRepoRef repo;

    private GitHubWebhookCheckRunPullRequestBaseBuilder() {}

    public static GitHubWebhookCheckRunPullRequestBaseBuilder builder() {
        return new GitHubWebhookCheckRunPullRequestBaseBuilder();
    }

    public static GitHubWebhookCheckRunPullRequestBaseBuilder builder(final GitHubWebhookCheckRunPullRequestBase from) {
        return new GitHubWebhookCheckRunPullRequestBaseBuilder()
                .ref(from.ref())
                .sha(from.sha())
                .repo(from.repo());
    }

    public GitHubWebhookCheckRunPullRequestBaseBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubWebhookCheckRunPullRequestBaseBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubWebhookCheckRunPullRequestBaseBuilder repo(final GitHubWebhookRepoRef repo) {
        this.repo = repo;
        return this;
    }

    public GitHubWebhookCheckRunPullRequestBase build() {
        return new GitHubWebhookCheckRunPullRequestBase(ref, sha, repo);
    }
}
