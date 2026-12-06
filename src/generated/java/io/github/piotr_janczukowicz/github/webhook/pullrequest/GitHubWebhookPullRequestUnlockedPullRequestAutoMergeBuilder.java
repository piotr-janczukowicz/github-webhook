package io.github.piotr_janczukowicz.github.webhook.pullrequest;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestAutoMergeMergeMethod;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;

@Generated
public final class GitHubWebhookPullRequestUnlockedPullRequestAutoMergeBuilder {

    private String commitMessage;
    private String commitTitle;
    private GitHubWebhookUser enabledBy;
    private GitHubWebhookPullRequestAutoMergeMergeMethod mergeMethod;

    private GitHubWebhookPullRequestUnlockedPullRequestAutoMergeBuilder() {}

    public static GitHubWebhookPullRequestUnlockedPullRequestAutoMergeBuilder builder() {
        return new GitHubWebhookPullRequestUnlockedPullRequestAutoMergeBuilder();
    }

    public static GitHubWebhookPullRequestUnlockedPullRequestAutoMergeBuilder builder(final GitHubWebhookPullRequestUnlockedPullRequestAutoMerge from) {
        return new GitHubWebhookPullRequestUnlockedPullRequestAutoMergeBuilder()
                .commitMessage(from.commitMessage())
                .commitTitle(from.commitTitle())
                .enabledBy(from.enabledBy())
                .mergeMethod(from.mergeMethod());
    }

    public GitHubWebhookPullRequestUnlockedPullRequestAutoMergeBuilder commitMessage(final String commitMessage) {
        this.commitMessage = commitMessage;
        return this;
    }

    public GitHubWebhookPullRequestUnlockedPullRequestAutoMergeBuilder commitTitle(final String commitTitle) {
        this.commitTitle = commitTitle;
        return this;
    }

    public GitHubWebhookPullRequestUnlockedPullRequestAutoMergeBuilder enabledBy(final GitHubWebhookUser enabledBy) {
        this.enabledBy = enabledBy;
        return this;
    }

    public GitHubWebhookPullRequestUnlockedPullRequestAutoMergeBuilder mergeMethod(final GitHubWebhookPullRequestAutoMergeMergeMethod mergeMethod) {
        this.mergeMethod = mergeMethod;
        return this;
    }

    public GitHubWebhookPullRequestUnlockedPullRequestAutoMerge build() {
        return new GitHubWebhookPullRequestUnlockedPullRequestAutoMerge(commitMessage, commitTitle, enabledBy, mergeMethod);
    }
}
