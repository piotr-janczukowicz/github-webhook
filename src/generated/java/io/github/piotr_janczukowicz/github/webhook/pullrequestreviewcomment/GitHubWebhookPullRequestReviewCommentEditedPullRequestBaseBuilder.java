package io.github.piotr_janczukowicz.github.webhook.pullrequestreviewcomment;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;

@Generated
public final class GitHubWebhookPullRequestReviewCommentEditedPullRequestBaseBuilder {

    private String label;
    private String ref;
    private GitHubWebhookRepository repo;
    private String sha;
    private GitHubWebhookUser user;

    private GitHubWebhookPullRequestReviewCommentEditedPullRequestBaseBuilder() {}

    public static GitHubWebhookPullRequestReviewCommentEditedPullRequestBaseBuilder builder() {
        return new GitHubWebhookPullRequestReviewCommentEditedPullRequestBaseBuilder();
    }

    public static GitHubWebhookPullRequestReviewCommentEditedPullRequestBaseBuilder builder(final GitHubWebhookPullRequestReviewCommentEditedPullRequestBase from) {
        return new GitHubWebhookPullRequestReviewCommentEditedPullRequestBaseBuilder()
                .label(from.label())
                .ref(from.ref())
                .repo(from.repo())
                .sha(from.sha())
                .user(from.user());
    }

    public GitHubWebhookPullRequestReviewCommentEditedPullRequestBaseBuilder label(final String label) {
        this.label = label;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentEditedPullRequestBaseBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentEditedPullRequestBaseBuilder repo(final GitHubWebhookRepository repo) {
        this.repo = repo;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentEditedPullRequestBaseBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentEditedPullRequestBaseBuilder user(final GitHubWebhookUser user) {
        this.user = user;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentEditedPullRequestBase build() {
        return new GitHubWebhookPullRequestReviewCommentEditedPullRequestBase(label, ref, repo, sha, user);
    }
}
