package io.github.piotr_janczukowicz.github.webhook.repository;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookRepositoryRenamedChangesBuilder {

    private GitHubWebhookRepositoryRenamedChangesRepository repository;

    private GitHubWebhookRepositoryRenamedChangesBuilder() {}

    public static GitHubWebhookRepositoryRenamedChangesBuilder builder() {
        return new GitHubWebhookRepositoryRenamedChangesBuilder();
    }

    public static GitHubWebhookRepositoryRenamedChangesBuilder builder(final GitHubWebhookRepositoryRenamedChanges from) {
        return new GitHubWebhookRepositoryRenamedChangesBuilder()
                .repository(from.repository());
    }

    public GitHubWebhookRepositoryRenamedChangesBuilder repository(final GitHubWebhookRepositoryRenamedChangesRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookRepositoryRenamedChanges build() {
        return new GitHubWebhookRepositoryRenamedChanges(repository);
    }
}
