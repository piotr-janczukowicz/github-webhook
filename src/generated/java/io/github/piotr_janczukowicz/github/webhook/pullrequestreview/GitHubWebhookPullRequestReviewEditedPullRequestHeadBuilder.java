package io.github.piotr_janczukowicz.github.webhook.pullrequestreview;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;

@Generated
public final class GitHubWebhookPullRequestReviewEditedPullRequestHeadBuilder {

    private String label;
    private String ref;
    private GitHubWebhookPullRequestReviewEditedPullRequestBaseRepo repo;
    private String sha;
    private GitHubWebhookUser user;

    private GitHubWebhookPullRequestReviewEditedPullRequestHeadBuilder() {}

    public static GitHubWebhookPullRequestReviewEditedPullRequestHeadBuilder builder() {
        return new GitHubWebhookPullRequestReviewEditedPullRequestHeadBuilder();
    }

    public static GitHubWebhookPullRequestReviewEditedPullRequestHeadBuilder builder(final GitHubWebhookPullRequestReviewEditedPullRequestHead from) {
        return new GitHubWebhookPullRequestReviewEditedPullRequestHeadBuilder()
                .label(from.label())
                .ref(from.ref())
                .repo(from.repo())
                .sha(from.sha())
                .user(from.user());
    }

    public GitHubWebhookPullRequestReviewEditedPullRequestHeadBuilder label(final String label) {
        this.label = label;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedPullRequestHeadBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedPullRequestHeadBuilder repo(final GitHubWebhookPullRequestReviewEditedPullRequestBaseRepo repo) {
        this.repo = repo;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedPullRequestHeadBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedPullRequestHeadBuilder user(final GitHubWebhookUser user) {
        this.user = user;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedPullRequestHead build() {
        return new GitHubWebhookPullRequestReviewEditedPullRequestHead(label, ref, repo, sha, user);
    }
}
