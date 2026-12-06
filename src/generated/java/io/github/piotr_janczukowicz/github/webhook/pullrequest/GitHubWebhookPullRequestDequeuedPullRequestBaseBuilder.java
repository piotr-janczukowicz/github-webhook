package io.github.piotr_janczukowicz.github.webhook.pullrequest;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;

@Generated
public final class GitHubWebhookPullRequestDequeuedPullRequestBaseBuilder {

    private String label;
    private String ref;
    private GitHubWebhookPullRequestDequeuedPullRequestBaseRepo repo;
    private String sha;
    private GitHubWebhookUser user;

    private GitHubWebhookPullRequestDequeuedPullRequestBaseBuilder() {}

    public static GitHubWebhookPullRequestDequeuedPullRequestBaseBuilder builder() {
        return new GitHubWebhookPullRequestDequeuedPullRequestBaseBuilder();
    }

    public static GitHubWebhookPullRequestDequeuedPullRequestBaseBuilder builder(final GitHubWebhookPullRequestDequeuedPullRequestBase from) {
        return new GitHubWebhookPullRequestDequeuedPullRequestBaseBuilder()
                .label(from.label())
                .ref(from.ref())
                .repo(from.repo())
                .sha(from.sha())
                .user(from.user());
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseBuilder label(final String label) {
        this.label = label;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseBuilder repo(final GitHubWebhookPullRequestDequeuedPullRequestBaseRepo repo) {
        this.repo = repo;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseBuilder user(final GitHubWebhookUser user) {
        this.user = user;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBase build() {
        return new GitHubWebhookPullRequestDequeuedPullRequestBase(label, ref, repo, sha, user);
    }
}
