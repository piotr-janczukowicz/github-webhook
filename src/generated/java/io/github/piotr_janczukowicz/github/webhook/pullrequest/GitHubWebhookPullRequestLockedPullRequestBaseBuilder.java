package io.github.piotr_janczukowicz.github.webhook.pullrequest;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;

@Generated
public final class GitHubWebhookPullRequestLockedPullRequestBaseBuilder {

    private String label;
    private String ref;
    private GitHubWebhookPullRequestLockedPullRequestBaseRepo repo;
    private String sha;
    private GitHubWebhookUser user;

    private GitHubWebhookPullRequestLockedPullRequestBaseBuilder() {}

    public static GitHubWebhookPullRequestLockedPullRequestBaseBuilder builder() {
        return new GitHubWebhookPullRequestLockedPullRequestBaseBuilder();
    }

    public static GitHubWebhookPullRequestLockedPullRequestBaseBuilder builder(final GitHubWebhookPullRequestLockedPullRequestBase from) {
        return new GitHubWebhookPullRequestLockedPullRequestBaseBuilder()
                .label(from.label())
                .ref(from.ref())
                .repo(from.repo())
                .sha(from.sha())
                .user(from.user());
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseBuilder label(final String label) {
        this.label = label;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseBuilder repo(final GitHubWebhookPullRequestLockedPullRequestBaseRepo repo) {
        this.repo = repo;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseBuilder user(final GitHubWebhookUser user) {
        this.user = user;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBase build() {
        return new GitHubWebhookPullRequestLockedPullRequestBase(label, ref, repo, sha, user);
    }
}
