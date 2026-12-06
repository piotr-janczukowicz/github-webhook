package io.github.piotr_janczukowicz.github.webhook.pullrequestreview;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;

@Generated
public final class GitHubWebhookPullRequestReviewSubmittedPullRequestHeadBuilder {

    private String label;
    private String ref;
    private GitHubWebhookSimplePullRequestBaseRepo repo;
    private String sha;
    private GitHubWebhookUser user;

    private GitHubWebhookPullRequestReviewSubmittedPullRequestHeadBuilder() {}

    public static GitHubWebhookPullRequestReviewSubmittedPullRequestHeadBuilder builder() {
        return new GitHubWebhookPullRequestReviewSubmittedPullRequestHeadBuilder();
    }

    public static GitHubWebhookPullRequestReviewSubmittedPullRequestHeadBuilder builder(final GitHubWebhookPullRequestReviewSubmittedPullRequestHead from) {
        return new GitHubWebhookPullRequestReviewSubmittedPullRequestHeadBuilder()
                .label(from.label())
                .ref(from.ref())
                .repo(from.repo())
                .sha(from.sha())
                .user(from.user());
    }

    public GitHubWebhookPullRequestReviewSubmittedPullRequestHeadBuilder label(final String label) {
        this.label = label;
        return this;
    }

    public GitHubWebhookPullRequestReviewSubmittedPullRequestHeadBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubWebhookPullRequestReviewSubmittedPullRequestHeadBuilder repo(final GitHubWebhookSimplePullRequestBaseRepo repo) {
        this.repo = repo;
        return this;
    }

    public GitHubWebhookPullRequestReviewSubmittedPullRequestHeadBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubWebhookPullRequestReviewSubmittedPullRequestHeadBuilder user(final GitHubWebhookUser user) {
        this.user = user;
        return this;
    }

    public GitHubWebhookPullRequestReviewSubmittedPullRequestHead build() {
        return new GitHubWebhookPullRequestReviewSubmittedPullRequestHead(label, ref, repo, sha, user);
    }
}
