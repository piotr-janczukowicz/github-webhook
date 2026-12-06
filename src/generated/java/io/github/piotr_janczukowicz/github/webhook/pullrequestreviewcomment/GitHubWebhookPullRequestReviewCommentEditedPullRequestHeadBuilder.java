package io.github.piotr_janczukowicz.github.webhook.pullrequestreviewcomment;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;

@Generated
public final class GitHubWebhookPullRequestReviewCommentEditedPullRequestHeadBuilder {

    private String label;
    private String ref;
    private GitHubWebhookRepository repo;
    private String sha;
    private GitHubWebhookUser user;

    private GitHubWebhookPullRequestReviewCommentEditedPullRequestHeadBuilder() {}

    public static GitHubWebhookPullRequestReviewCommentEditedPullRequestHeadBuilder builder() {
        return new GitHubWebhookPullRequestReviewCommentEditedPullRequestHeadBuilder();
    }

    public static GitHubWebhookPullRequestReviewCommentEditedPullRequestHeadBuilder builder(final GitHubWebhookPullRequestReviewCommentEditedPullRequestHead from) {
        return new GitHubWebhookPullRequestReviewCommentEditedPullRequestHeadBuilder()
                .label(from.label())
                .ref(from.ref())
                .repo(from.repo())
                .sha(from.sha())
                .user(from.user());
    }

    public GitHubWebhookPullRequestReviewCommentEditedPullRequestHeadBuilder label(final String label) {
        this.label = label;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentEditedPullRequestHeadBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentEditedPullRequestHeadBuilder repo(final GitHubWebhookRepository repo) {
        this.repo = repo;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentEditedPullRequestHeadBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentEditedPullRequestHeadBuilder user(final GitHubWebhookUser user) {
        this.user = user;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentEditedPullRequestHead build() {
        return new GitHubWebhookPullRequestReviewCommentEditedPullRequestHead(label, ref, repo, sha, user);
    }
}
