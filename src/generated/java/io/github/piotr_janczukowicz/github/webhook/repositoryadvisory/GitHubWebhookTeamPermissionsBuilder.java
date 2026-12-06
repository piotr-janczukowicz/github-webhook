package io.github.piotr_janczukowicz.github.webhook.repositoryadvisory;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookTeamPermissionsBuilder {

    private boolean pull;
    private boolean triage;
    private boolean push;
    private boolean maintain;
    private boolean admin;

    private GitHubWebhookTeamPermissionsBuilder() {}

    public static GitHubWebhookTeamPermissionsBuilder builder() {
        return new GitHubWebhookTeamPermissionsBuilder();
    }

    public static GitHubWebhookTeamPermissionsBuilder builder(final GitHubWebhookTeamPermissions from) {
        return new GitHubWebhookTeamPermissionsBuilder()
                .pull(from.pull())
                .triage(from.triage())
                .push(from.push())
                .maintain(from.maintain())
                .admin(from.admin());
    }

    public GitHubWebhookTeamPermissionsBuilder pull(final boolean pull) {
        this.pull = pull;
        return this;
    }

    public GitHubWebhookTeamPermissionsBuilder triage(final boolean triage) {
        this.triage = triage;
        return this;
    }

    public GitHubWebhookTeamPermissionsBuilder push(final boolean push) {
        this.push = push;
        return this;
    }

    public GitHubWebhookTeamPermissionsBuilder maintain(final boolean maintain) {
        this.maintain = maintain;
        return this;
    }

    public GitHubWebhookTeamPermissionsBuilder admin(final boolean admin) {
        this.admin = admin;
        return this;
    }

    public GitHubWebhookTeamPermissions build() {
        return new GitHubWebhookTeamPermissions(pull, triage, push, maintain, admin);
    }
}
