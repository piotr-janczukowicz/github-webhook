package io.github.piotr_janczukowicz.github.webhook.repository;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookRepositoryTransferredChangesBuilder {

    private GitHubWebhookRepositoryTransferredChangesOwner owner;

    private GitHubWebhookRepositoryTransferredChangesBuilder() {}

    public static GitHubWebhookRepositoryTransferredChangesBuilder builder() {
        return new GitHubWebhookRepositoryTransferredChangesBuilder();
    }

    public static GitHubWebhookRepositoryTransferredChangesBuilder builder(final GitHubWebhookRepositoryTransferredChanges from) {
        return new GitHubWebhookRepositoryTransferredChangesBuilder()
                .owner(from.owner());
    }

    public GitHubWebhookRepositoryTransferredChangesBuilder owner(final GitHubWebhookRepositoryTransferredChangesOwner owner) {
        this.owner = owner;
        return this;
    }

    public GitHubWebhookRepositoryTransferredChanges build() {
        return new GitHubWebhookRepositoryTransferredChanges(owner);
    }
}
