package io.github.piotr_janczukowicz.github.webhook.pullrequestreview;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;

@Generated
public final class GitHubWebhookSimplePullRequestBaseBuilder {

    private String label;
    private String ref;
    private GitHubWebhookSimplePullRequestBaseRepo repo;
    private String sha;
    private GitHubWebhookUser user;

    private GitHubWebhookSimplePullRequestBaseBuilder() {}

    public static GitHubWebhookSimplePullRequestBaseBuilder builder() {
        return new GitHubWebhookSimplePullRequestBaseBuilder();
    }

    public static GitHubWebhookSimplePullRequestBaseBuilder builder(final GitHubWebhookSimplePullRequestBase from) {
        return new GitHubWebhookSimplePullRequestBaseBuilder()
                .label(from.label())
                .ref(from.ref())
                .repo(from.repo())
                .sha(from.sha())
                .user(from.user());
    }

    public GitHubWebhookSimplePullRequestBaseBuilder label(final String label) {
        this.label = label;
        return this;
    }

    public GitHubWebhookSimplePullRequestBaseBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubWebhookSimplePullRequestBaseBuilder repo(final GitHubWebhookSimplePullRequestBaseRepo repo) {
        this.repo = repo;
        return this;
    }

    public GitHubWebhookSimplePullRequestBaseBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubWebhookSimplePullRequestBaseBuilder user(final GitHubWebhookUser user) {
        this.user = user;
        return this;
    }

    public GitHubWebhookSimplePullRequestBase build() {
        return new GitHubWebhookSimplePullRequestBase(label, ref, repo, sha, user);
    }
}
