package io.github.piotr_janczukowicz.github.webhook.pullrequestreview;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;

@Generated
public final class GitHubWebhookSimplePullRequestHeadBuilder {

    private String label;
    private String ref;
    private GitHubWebhookSimplePullRequestBaseRepo repo;
    private String sha;
    private GitHubWebhookUser user;

    private GitHubWebhookSimplePullRequestHeadBuilder() {}

    public static GitHubWebhookSimplePullRequestHeadBuilder builder() {
        return new GitHubWebhookSimplePullRequestHeadBuilder();
    }

    public static GitHubWebhookSimplePullRequestHeadBuilder builder(final GitHubWebhookSimplePullRequestHead from) {
        return new GitHubWebhookSimplePullRequestHeadBuilder()
                .label(from.label())
                .ref(from.ref())
                .repo(from.repo())
                .sha(from.sha())
                .user(from.user());
    }

    public GitHubWebhookSimplePullRequestHeadBuilder label(final String label) {
        this.label = label;
        return this;
    }

    public GitHubWebhookSimplePullRequestHeadBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubWebhookSimplePullRequestHeadBuilder repo(final GitHubWebhookSimplePullRequestBaseRepo repo) {
        this.repo = repo;
        return this;
    }

    public GitHubWebhookSimplePullRequestHeadBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubWebhookSimplePullRequestHeadBuilder user(final GitHubWebhookUser user) {
        this.user = user;
        return this;
    }

    public GitHubWebhookSimplePullRequestHead build() {
        return new GitHubWebhookSimplePullRequestHead(label, ref, repo, sha, user);
    }
}
