package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookRepositoryPermissionsBuilder {

    private boolean admin;
    private boolean pull;
    private Boolean triage;
    private boolean push;
    private Boolean maintain;

    private GitHubWebhookRepositoryPermissionsBuilder() {}

    public static GitHubWebhookRepositoryPermissionsBuilder builder() {
        return new GitHubWebhookRepositoryPermissionsBuilder();
    }

    public static GitHubWebhookRepositoryPermissionsBuilder builder(final GitHubWebhookRepositoryPermissions from) {
        return new GitHubWebhookRepositoryPermissionsBuilder()
                .admin(from.admin())
                .pull(from.pull())
                .triage(from.triage())
                .push(from.push())
                .maintain(from.maintain());
    }

    public GitHubWebhookRepositoryPermissionsBuilder admin(final boolean admin) {
        this.admin = admin;
        return this;
    }

    public GitHubWebhookRepositoryPermissionsBuilder pull(final boolean pull) {
        this.pull = pull;
        return this;
    }

    public GitHubWebhookRepositoryPermissionsBuilder triage(final Boolean triage) {
        this.triage = triage;
        return this;
    }

    public GitHubWebhookRepositoryPermissionsBuilder push(final boolean push) {
        this.push = push;
        return this;
    }

    public GitHubWebhookRepositoryPermissionsBuilder maintain(final Boolean maintain) {
        this.maintain = maintain;
        return this;
    }

    public GitHubWebhookRepositoryPermissions build() {
        return new GitHubWebhookRepositoryPermissions(admin, pull, triage, push, maintain);
    }
}
