package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookAutoMergeBuilder {

    private GitHubWebhookSimpleUser enabledBy;
    private GitHubWebhookPullRequestAutoMergeMergeMethod mergeMethod;
    private String commitTitle;
    private String commitMessage;

    private GitHubWebhookAutoMergeBuilder() {}

    public static GitHubWebhookAutoMergeBuilder builder() {
        return new GitHubWebhookAutoMergeBuilder();
    }

    public static GitHubWebhookAutoMergeBuilder builder(final GitHubWebhookAutoMerge from) {
        return new GitHubWebhookAutoMergeBuilder()
                .enabledBy(from.enabledBy())
                .mergeMethod(from.mergeMethod())
                .commitTitle(from.commitTitle())
                .commitMessage(from.commitMessage());
    }

    public GitHubWebhookAutoMergeBuilder enabledBy(final GitHubWebhookSimpleUser enabledBy) {
        this.enabledBy = enabledBy;
        return this;
    }

    public GitHubWebhookAutoMergeBuilder mergeMethod(final GitHubWebhookPullRequestAutoMergeMergeMethod mergeMethod) {
        this.mergeMethod = mergeMethod;
        return this;
    }

    public GitHubWebhookAutoMergeBuilder commitTitle(final String commitTitle) {
        this.commitTitle = commitTitle;
        return this;
    }

    public GitHubWebhookAutoMergeBuilder commitMessage(final String commitMessage) {
        this.commitMessage = commitMessage;
        return this;
    }

    public GitHubWebhookAutoMerge build() {
        return new GitHubWebhookAutoMerge(enabledBy, mergeMethod, commitTitle, commitMessage);
    }
}
