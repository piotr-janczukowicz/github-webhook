package io.github.piotr_janczukowicz.github.webhook.repository;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;

@Generated
public final class GitHubWebhookRepositoryTransferredChangesOwnerFromBuilder {

    private GitHubWebhookOrganization organization;
    private GitHubWebhookUser user;

    private GitHubWebhookRepositoryTransferredChangesOwnerFromBuilder() {}

    public static GitHubWebhookRepositoryTransferredChangesOwnerFromBuilder builder() {
        return new GitHubWebhookRepositoryTransferredChangesOwnerFromBuilder();
    }

    public static GitHubWebhookRepositoryTransferredChangesOwnerFromBuilder builder(final GitHubWebhookRepositoryTransferredChangesOwnerFrom from) {
        return new GitHubWebhookRepositoryTransferredChangesOwnerFromBuilder()
                .organization(from.organization())
                .user(from.user());
    }

    public GitHubWebhookRepositoryTransferredChangesOwnerFromBuilder organization(final GitHubWebhookOrganization organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookRepositoryTransferredChangesOwnerFromBuilder user(final GitHubWebhookUser user) {
        this.user = user;
        return this;
    }

    public GitHubWebhookRepositoryTransferredChangesOwnerFrom build() {
        return new GitHubWebhookRepositoryTransferredChangesOwnerFrom(organization, user);
    }
}
