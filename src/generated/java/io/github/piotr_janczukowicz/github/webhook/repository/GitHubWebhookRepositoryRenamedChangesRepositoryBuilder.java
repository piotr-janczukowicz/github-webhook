package io.github.piotr_janczukowicz.github.webhook.repository;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssuesEditedChangesBody;

@Generated
public final class GitHubWebhookRepositoryRenamedChangesRepositoryBuilder {

    private GitHubWebhookIssuesEditedChangesBody name;

    private GitHubWebhookRepositoryRenamedChangesRepositoryBuilder() {}

    public static GitHubWebhookRepositoryRenamedChangesRepositoryBuilder builder() {
        return new GitHubWebhookRepositoryRenamedChangesRepositoryBuilder();
    }

    public static GitHubWebhookRepositoryRenamedChangesRepositoryBuilder builder(final GitHubWebhookRepositoryRenamedChangesRepository from) {
        return new GitHubWebhookRepositoryRenamedChangesRepositoryBuilder()
                .name(from.name());
    }

    public GitHubWebhookRepositoryRenamedChangesRepositoryBuilder name(final GitHubWebhookIssuesEditedChangesBody name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookRepositoryRenamedChangesRepository build() {
        return new GitHubWebhookRepositoryRenamedChangesRepository(name);
    }
}
