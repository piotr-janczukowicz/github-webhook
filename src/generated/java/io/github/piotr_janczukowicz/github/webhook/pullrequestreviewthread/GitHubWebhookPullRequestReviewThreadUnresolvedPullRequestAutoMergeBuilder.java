package io.github.piotr_janczukowicz.github.webhook.pullrequestreviewthread;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestAutoMergeMergeMethod;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;

@Generated
public final class GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestAutoMergeBuilder {

    private String commitMessage;
    private String commitTitle;
    private GitHubWebhookUser enabledBy;
    private GitHubWebhookPullRequestAutoMergeMergeMethod mergeMethod;

    private GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestAutoMergeBuilder() {}

    public static GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestAutoMergeBuilder builder() {
        return new GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestAutoMergeBuilder();
    }

    public static GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestAutoMergeBuilder builder(final GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestAutoMerge from) {
        return new GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestAutoMergeBuilder()
                .commitMessage(from.commitMessage())
                .commitTitle(from.commitTitle())
                .enabledBy(from.enabledBy())
                .mergeMethod(from.mergeMethod());
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestAutoMergeBuilder commitMessage(final String commitMessage) {
        this.commitMessage = commitMessage;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestAutoMergeBuilder commitTitle(final String commitTitle) {
        this.commitTitle = commitTitle;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestAutoMergeBuilder enabledBy(final GitHubWebhookUser enabledBy) {
        this.enabledBy = enabledBy;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestAutoMergeBuilder mergeMethod(final GitHubWebhookPullRequestAutoMergeMergeMethod mergeMethod) {
        this.mergeMethod = mergeMethod;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestAutoMerge build() {
        return new GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestAutoMerge(commitMessage, commitTitle, enabledBy, mergeMethod);
    }
}
