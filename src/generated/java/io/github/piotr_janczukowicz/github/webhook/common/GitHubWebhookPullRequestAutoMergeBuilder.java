package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookPullRequestAutoMergeBuilder {

    private String commitMessage;
    private String commitTitle;
    private GitHubWebhookUser enabledBy;
    private GitHubWebhookPullRequestAutoMergeMergeMethod mergeMethod;

    private GitHubWebhookPullRequestAutoMergeBuilder() {}

    public static GitHubWebhookPullRequestAutoMergeBuilder builder() {
        return new GitHubWebhookPullRequestAutoMergeBuilder();
    }

    public static GitHubWebhookPullRequestAutoMergeBuilder builder(final GitHubWebhookPullRequestAutoMerge from) {
        return new GitHubWebhookPullRequestAutoMergeBuilder()
                .commitMessage(from.commitMessage())
                .commitTitle(from.commitTitle())
                .enabledBy(from.enabledBy())
                .mergeMethod(from.mergeMethod());
    }

    public GitHubWebhookPullRequestAutoMergeBuilder commitMessage(final String commitMessage) {
        this.commitMessage = commitMessage;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeBuilder commitTitle(final String commitTitle) {
        this.commitTitle = commitTitle;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeBuilder enabledBy(final GitHubWebhookUser enabledBy) {
        this.enabledBy = enabledBy;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeBuilder mergeMethod(final GitHubWebhookPullRequestAutoMergeMergeMethod mergeMethod) {
        this.mergeMethod = mergeMethod;
        return this;
    }

    public GitHubWebhookPullRequestAutoMerge build() {
        return new GitHubWebhookPullRequestAutoMerge(commitMessage, commitTitle, enabledBy, mergeMethod);
    }
}
