package io.github.piotr_janczukowicz.github.webhook.pullrequest;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;

@Generated
public final class GitHubWebhookPullRequestUnlockedPullRequestHeadBuilder {

    private String label;
    private String ref;
    private GitHubWebhookPullRequestLockedPullRequestBaseRepo repo;
    private String sha;
    private GitHubWebhookUser user;

    private GitHubWebhookPullRequestUnlockedPullRequestHeadBuilder() {}

    public static GitHubWebhookPullRequestUnlockedPullRequestHeadBuilder builder() {
        return new GitHubWebhookPullRequestUnlockedPullRequestHeadBuilder();
    }

    public static GitHubWebhookPullRequestUnlockedPullRequestHeadBuilder builder(final GitHubWebhookPullRequestUnlockedPullRequestHead from) {
        return new GitHubWebhookPullRequestUnlockedPullRequestHeadBuilder()
                .label(from.label())
                .ref(from.ref())
                .repo(from.repo())
                .sha(from.sha())
                .user(from.user());
    }

    public GitHubWebhookPullRequestUnlockedPullRequestHeadBuilder label(final String label) {
        this.label = label;
        return this;
    }

    public GitHubWebhookPullRequestUnlockedPullRequestHeadBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubWebhookPullRequestUnlockedPullRequestHeadBuilder repo(final GitHubWebhookPullRequestLockedPullRequestBaseRepo repo) {
        this.repo = repo;
        return this;
    }

    public GitHubWebhookPullRequestUnlockedPullRequestHeadBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubWebhookPullRequestUnlockedPullRequestHeadBuilder user(final GitHubWebhookUser user) {
        this.user = user;
        return this;
    }

    public GitHubWebhookPullRequestUnlockedPullRequestHead build() {
        return new GitHubWebhookPullRequestUnlockedPullRequestHead(label, ref, repo, sha, user);
    }
}
