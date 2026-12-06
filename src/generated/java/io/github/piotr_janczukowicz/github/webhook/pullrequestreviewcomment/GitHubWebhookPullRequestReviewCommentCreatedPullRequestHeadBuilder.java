package io.github.piotr_janczukowicz.github.webhook.pullrequestreviewcomment;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;

@Generated
public final class GitHubWebhookPullRequestReviewCommentCreatedPullRequestHeadBuilder {

    private String label;
    private String ref;
    private GitHubWebhookPullRequestReviewCommentCreatedPullRequestHeadRepo repo;
    private String sha;
    private GitHubWebhookUser user;

    private GitHubWebhookPullRequestReviewCommentCreatedPullRequestHeadBuilder() {}

    public static GitHubWebhookPullRequestReviewCommentCreatedPullRequestHeadBuilder builder() {
        return new GitHubWebhookPullRequestReviewCommentCreatedPullRequestHeadBuilder();
    }

    public static GitHubWebhookPullRequestReviewCommentCreatedPullRequestHeadBuilder builder(final GitHubWebhookPullRequestReviewCommentCreatedPullRequestHead from) {
        return new GitHubWebhookPullRequestReviewCommentCreatedPullRequestHeadBuilder()
                .label(from.label())
                .ref(from.ref())
                .repo(from.repo())
                .sha(from.sha())
                .user(from.user());
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestHeadBuilder label(final String label) {
        this.label = label;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestHeadBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestHeadBuilder repo(final GitHubWebhookPullRequestReviewCommentCreatedPullRequestHeadRepo repo) {
        this.repo = repo;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestHeadBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestHeadBuilder user(final GitHubWebhookUser user) {
        this.user = user;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestHead build() {
        return new GitHubWebhookPullRequestReviewCommentCreatedPullRequestHead(label, ref, repo, sha, user);
    }
}
