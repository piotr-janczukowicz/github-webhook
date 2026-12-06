package io.github.piotr_janczukowicz.github.webhook.status;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookStatusBranchBuilder {

    private GitHubWebhookStatusBranchCommit commit;
    private String name;
    private boolean isProtected;

    private GitHubWebhookStatusBranchBuilder() {}

    public static GitHubWebhookStatusBranchBuilder builder() {
        return new GitHubWebhookStatusBranchBuilder();
    }

    public static GitHubWebhookStatusBranchBuilder builder(final GitHubWebhookStatusBranch from) {
        return new GitHubWebhookStatusBranchBuilder()
                .commit(from.commit())
                .name(from.name())
                .isProtected(from.isProtected());
    }

    public GitHubWebhookStatusBranchBuilder commit(final GitHubWebhookStatusBranchCommit commit) {
        this.commit = commit;
        return this;
    }

    public GitHubWebhookStatusBranchBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookStatusBranchBuilder isProtected(final boolean isProtected) {
        this.isProtected = isProtected;
        return this;
    }

    public GitHubWebhookStatusBranch build() {
        return new GitHubWebhookStatusBranch(commit, name, isProtected);
    }
}
