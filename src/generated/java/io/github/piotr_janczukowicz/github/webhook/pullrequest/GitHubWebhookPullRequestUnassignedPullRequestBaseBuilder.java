package io.github.piotr_janczukowicz.github.webhook.pullrequest;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;

@Generated
public final class GitHubWebhookPullRequestUnassignedPullRequestBaseBuilder {

    private String label;
    private String ref;
    private GitHubWebhookPullRequestLockedPullRequestBaseRepo repo;
    private String sha;
    private GitHubWebhookUser user;

    private GitHubWebhookPullRequestUnassignedPullRequestBaseBuilder() {}

    public static GitHubWebhookPullRequestUnassignedPullRequestBaseBuilder builder() {
        return new GitHubWebhookPullRequestUnassignedPullRequestBaseBuilder();
    }

    public static GitHubWebhookPullRequestUnassignedPullRequestBaseBuilder builder(final GitHubWebhookPullRequestUnassignedPullRequestBase from) {
        return new GitHubWebhookPullRequestUnassignedPullRequestBaseBuilder()
                .label(from.label())
                .ref(from.ref())
                .repo(from.repo())
                .sha(from.sha())
                .user(from.user());
    }

    public GitHubWebhookPullRequestUnassignedPullRequestBaseBuilder label(final String label) {
        this.label = label;
        return this;
    }

    public GitHubWebhookPullRequestUnassignedPullRequestBaseBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubWebhookPullRequestUnassignedPullRequestBaseBuilder repo(final GitHubWebhookPullRequestLockedPullRequestBaseRepo repo) {
        this.repo = repo;
        return this;
    }

    public GitHubWebhookPullRequestUnassignedPullRequestBaseBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubWebhookPullRequestUnassignedPullRequestBaseBuilder user(final GitHubWebhookUser user) {
        this.user = user;
        return this;
    }

    public GitHubWebhookPullRequestUnassignedPullRequestBase build() {
        return new GitHubWebhookPullRequestUnassignedPullRequestBase(label, ref, repo, sha, user);
    }
}
