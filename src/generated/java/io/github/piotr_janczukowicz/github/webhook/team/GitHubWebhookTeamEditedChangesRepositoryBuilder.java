package io.github.piotr_janczukowicz.github.webhook.team;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookTeamEditedChangesRepositoryBuilder {

    private GitHubWebhookTeamEditedChangesRepositoryPermissions permissions;

    private GitHubWebhookTeamEditedChangesRepositoryBuilder() {}

    public static GitHubWebhookTeamEditedChangesRepositoryBuilder builder() {
        return new GitHubWebhookTeamEditedChangesRepositoryBuilder();
    }

    public static GitHubWebhookTeamEditedChangesRepositoryBuilder builder(final GitHubWebhookTeamEditedChangesRepository from) {
        return new GitHubWebhookTeamEditedChangesRepositoryBuilder()
                .permissions(from.permissions());
    }

    public GitHubWebhookTeamEditedChangesRepositoryBuilder permissions(final GitHubWebhookTeamEditedChangesRepositoryPermissions permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubWebhookTeamEditedChangesRepository build() {
        return new GitHubWebhookTeamEditedChangesRepository(permissions);
    }
}
