package io.github.piotr_janczukowicz.github.webhook.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookIssuesTransferredChangesBuilder {

    private GitHubWebhookIssuesTransferredChangesNewIssue newIssue;
    private GitHubWebhookIssuesTransferredChangesNewRepository newRepository;

    private GitHubWebhookIssuesTransferredChangesBuilder() {}

    public static GitHubWebhookIssuesTransferredChangesBuilder builder() {
        return new GitHubWebhookIssuesTransferredChangesBuilder();
    }

    public static GitHubWebhookIssuesTransferredChangesBuilder builder(final GitHubWebhookIssuesTransferredChanges from) {
        return new GitHubWebhookIssuesTransferredChangesBuilder()
                .newIssue(from.newIssue())
                .newRepository(from.newRepository());
    }

    public GitHubWebhookIssuesTransferredChangesBuilder newIssue(final GitHubWebhookIssuesTransferredChangesNewIssue newIssue) {
        this.newIssue = newIssue;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesBuilder newRepository(final GitHubWebhookIssuesTransferredChangesNewRepository newRepository) {
        this.newRepository = newRepository;
        return this;
    }

    public GitHubWebhookIssuesTransferredChanges build() {
        return new GitHubWebhookIssuesTransferredChanges(newIssue, newRepository);
    }
}
