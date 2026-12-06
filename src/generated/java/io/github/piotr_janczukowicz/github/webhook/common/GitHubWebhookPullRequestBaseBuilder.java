package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookPullRequestBaseBuilder {

    private String label;
    private String ref;
    private GitHubWebhookRepository repo;
    private String sha;
    private GitHubWebhookSimpleUser user;

    private GitHubWebhookPullRequestBaseBuilder() {}

    public static GitHubWebhookPullRequestBaseBuilder builder() {
        return new GitHubWebhookPullRequestBaseBuilder();
    }

    public static GitHubWebhookPullRequestBaseBuilder builder(final GitHubWebhookPullRequestBase from) {
        return new GitHubWebhookPullRequestBaseBuilder()
                .label(from.label())
                .ref(from.ref())
                .repo(from.repo())
                .sha(from.sha())
                .user(from.user());
    }

    public GitHubWebhookPullRequestBaseBuilder label(final String label) {
        this.label = label;
        return this;
    }

    public GitHubWebhookPullRequestBaseBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubWebhookPullRequestBaseBuilder repo(final GitHubWebhookRepository repo) {
        this.repo = repo;
        return this;
    }

    public GitHubWebhookPullRequestBaseBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubWebhookPullRequestBaseBuilder user(final GitHubWebhookSimpleUser user) {
        this.user = user;
        return this;
    }

    public GitHubWebhookPullRequestBase build() {
        return new GitHubWebhookPullRequestBase(label, ref, repo, sha, user);
    }
}
