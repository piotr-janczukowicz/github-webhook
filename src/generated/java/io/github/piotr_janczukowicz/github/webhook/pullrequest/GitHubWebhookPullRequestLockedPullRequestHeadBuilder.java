package io.github.piotr_janczukowicz.github.webhook.pullrequest;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;

@Generated
public final class GitHubWebhookPullRequestLockedPullRequestHeadBuilder {

    private String label;
    private String ref;
    private GitHubWebhookPullRequestLockedPullRequestBaseRepo repo;
    private String sha;
    private GitHubWebhookUser user;

    private GitHubWebhookPullRequestLockedPullRequestHeadBuilder() {}

    public static GitHubWebhookPullRequestLockedPullRequestHeadBuilder builder() {
        return new GitHubWebhookPullRequestLockedPullRequestHeadBuilder();
    }

    public static GitHubWebhookPullRequestLockedPullRequestHeadBuilder builder(final GitHubWebhookPullRequestLockedPullRequestHead from) {
        return new GitHubWebhookPullRequestLockedPullRequestHeadBuilder()
                .label(from.label())
                .ref(from.ref())
                .repo(from.repo())
                .sha(from.sha())
                .user(from.user());
    }

    public GitHubWebhookPullRequestLockedPullRequestHeadBuilder label(final String label) {
        this.label = label;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestHeadBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestHeadBuilder repo(final GitHubWebhookPullRequestLockedPullRequestBaseRepo repo) {
        this.repo = repo;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestHeadBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestHeadBuilder user(final GitHubWebhookUser user) {
        this.user = user;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestHead build() {
        return new GitHubWebhookPullRequestLockedPullRequestHead(label, ref, repo, sha, user);
    }
}
