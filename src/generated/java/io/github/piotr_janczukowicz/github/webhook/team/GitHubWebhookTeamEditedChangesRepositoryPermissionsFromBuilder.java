package io.github.piotr_janczukowicz.github.webhook.team;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookTeamEditedChangesRepositoryPermissionsFromBuilder {

    private Boolean admin;
    private Boolean pull;
    private Boolean push;

    private GitHubWebhookTeamEditedChangesRepositoryPermissionsFromBuilder() {}

    public static GitHubWebhookTeamEditedChangesRepositoryPermissionsFromBuilder builder() {
        return new GitHubWebhookTeamEditedChangesRepositoryPermissionsFromBuilder();
    }

    public static GitHubWebhookTeamEditedChangesRepositoryPermissionsFromBuilder builder(final GitHubWebhookTeamEditedChangesRepositoryPermissionsFrom from) {
        return new GitHubWebhookTeamEditedChangesRepositoryPermissionsFromBuilder()
                .admin(from.admin())
                .pull(from.pull())
                .push(from.push());
    }

    public GitHubWebhookTeamEditedChangesRepositoryPermissionsFromBuilder admin(final Boolean admin) {
        this.admin = admin;
        return this;
    }

    public GitHubWebhookTeamEditedChangesRepositoryPermissionsFromBuilder pull(final Boolean pull) {
        this.pull = pull;
        return this;
    }

    public GitHubWebhookTeamEditedChangesRepositoryPermissionsFromBuilder push(final Boolean push) {
        this.push = push;
        return this;
    }

    public GitHubWebhookTeamEditedChangesRepositoryPermissionsFrom build() {
        return new GitHubWebhookTeamEditedChangesRepositoryPermissionsFrom(admin, pull, push);
    }
}
