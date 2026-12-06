package io.github.piotr_janczukowicz.github.webhook.pullrequestreview;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;

@Generated
public final class GitHubWebhookPullRequestReviewEditedPullRequestBaseBuilder {

    private String label;
    private String ref;
    private GitHubWebhookPullRequestReviewEditedPullRequestBaseRepo repo;
    private String sha;
    private GitHubWebhookUser user;

    private GitHubWebhookPullRequestReviewEditedPullRequestBaseBuilder() {}

    public static GitHubWebhookPullRequestReviewEditedPullRequestBaseBuilder builder() {
        return new GitHubWebhookPullRequestReviewEditedPullRequestBaseBuilder();
    }

    public static GitHubWebhookPullRequestReviewEditedPullRequestBaseBuilder builder(final GitHubWebhookPullRequestReviewEditedPullRequestBase from) {
        return new GitHubWebhookPullRequestReviewEditedPullRequestBaseBuilder()
                .label(from.label())
                .ref(from.ref())
                .repo(from.repo())
                .sha(from.sha())
                .user(from.user());
    }

    public GitHubWebhookPullRequestReviewEditedPullRequestBaseBuilder label(final String label) {
        this.label = label;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedPullRequestBaseBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedPullRequestBaseBuilder repo(final GitHubWebhookPullRequestReviewEditedPullRequestBaseRepo repo) {
        this.repo = repo;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedPullRequestBaseBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedPullRequestBaseBuilder user(final GitHubWebhookUser user) {
        this.user = user;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedPullRequestBase build() {
        return new GitHubWebhookPullRequestReviewEditedPullRequestBase(label, ref, repo, sha, user);
    }
}
