package io.github.piotr_janczukowicz.github.webhook.repository;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookRepositoryTransferredChangesOwnerBuilder {

    private GitHubWebhookRepositoryTransferredChangesOwnerFrom from;

    private GitHubWebhookRepositoryTransferredChangesOwnerBuilder() {}

    public static GitHubWebhookRepositoryTransferredChangesOwnerBuilder builder() {
        return new GitHubWebhookRepositoryTransferredChangesOwnerBuilder();
    }

    public static GitHubWebhookRepositoryTransferredChangesOwnerBuilder builder(final GitHubWebhookRepositoryTransferredChangesOwner source) {
        return new GitHubWebhookRepositoryTransferredChangesOwnerBuilder()
                .from(source.from());
    }

    public GitHubWebhookRepositoryTransferredChangesOwnerBuilder from(final GitHubWebhookRepositoryTransferredChangesOwnerFrom from) {
        this.from = from;
        return this;
    }

    public GitHubWebhookRepositoryTransferredChangesOwner build() {
        return new GitHubWebhookRepositoryTransferredChangesOwner(from);
    }
}
