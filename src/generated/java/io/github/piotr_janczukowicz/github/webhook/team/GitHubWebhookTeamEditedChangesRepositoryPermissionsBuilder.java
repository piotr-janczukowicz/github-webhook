package io.github.piotr_janczukowicz.github.webhook.team;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookTeamEditedChangesRepositoryPermissionsBuilder {

    private GitHubWebhookTeamEditedChangesRepositoryPermissionsFrom from;

    private GitHubWebhookTeamEditedChangesRepositoryPermissionsBuilder() {}

    public static GitHubWebhookTeamEditedChangesRepositoryPermissionsBuilder builder() {
        return new GitHubWebhookTeamEditedChangesRepositoryPermissionsBuilder();
    }

    public static GitHubWebhookTeamEditedChangesRepositoryPermissionsBuilder builder(final GitHubWebhookTeamEditedChangesRepositoryPermissions source) {
        return new GitHubWebhookTeamEditedChangesRepositoryPermissionsBuilder()
                .from(source.from());
    }

    public GitHubWebhookTeamEditedChangesRepositoryPermissionsBuilder from(final GitHubWebhookTeamEditedChangesRepositoryPermissionsFrom from) {
        this.from = from;
        return this;
    }

    public GitHubWebhookTeamEditedChangesRepositoryPermissions build() {
        return new GitHubWebhookTeamEditedChangesRepositoryPermissions(from);
    }
}
