package io.github.piotr_janczukowicz.github.webhook.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookIssuesOpenedChangesBuilder {

    private GitHubWebhookIssuesOpenedChangesOldIssue oldIssue;
    private GitHubWebhookIssuesOpenedChangesOldRepository oldRepository;

    private GitHubWebhookIssuesOpenedChangesBuilder() {}

    public static GitHubWebhookIssuesOpenedChangesBuilder builder() {
        return new GitHubWebhookIssuesOpenedChangesBuilder();
    }

    public static GitHubWebhookIssuesOpenedChangesBuilder builder(final GitHubWebhookIssuesOpenedChanges from) {
        return new GitHubWebhookIssuesOpenedChangesBuilder()
                .oldIssue(from.oldIssue())
                .oldRepository(from.oldRepository());
    }

    public GitHubWebhookIssuesOpenedChangesBuilder oldIssue(final GitHubWebhookIssuesOpenedChangesOldIssue oldIssue) {
        this.oldIssue = oldIssue;
        return this;
    }

    public GitHubWebhookIssuesOpenedChangesBuilder oldRepository(final GitHubWebhookIssuesOpenedChangesOldRepository oldRepository) {
        this.oldRepository = oldRepository;
        return this;
    }

    public GitHubWebhookIssuesOpenedChanges build() {
        return new GitHubWebhookIssuesOpenedChanges(oldIssue, oldRepository);
    }
}
