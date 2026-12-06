package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookRepositoryTemplateRepositoryPermissionsBuilder {

    private Boolean admin;
    private Boolean maintain;
    private Boolean push;
    private Boolean triage;
    private Boolean pull;

    private GitHubWebhookRepositoryTemplateRepositoryPermissionsBuilder() {}

    public static GitHubWebhookRepositoryTemplateRepositoryPermissionsBuilder builder() {
        return new GitHubWebhookRepositoryTemplateRepositoryPermissionsBuilder();
    }

    public static GitHubWebhookRepositoryTemplateRepositoryPermissionsBuilder builder(final GitHubWebhookRepositoryTemplateRepositoryPermissions from) {
        return new GitHubWebhookRepositoryTemplateRepositoryPermissionsBuilder()
                .admin(from.admin())
                .maintain(from.maintain())
                .push(from.push())
                .triage(from.triage())
                .pull(from.pull());
    }

    public GitHubWebhookRepositoryTemplateRepositoryPermissionsBuilder admin(final Boolean admin) {
        this.admin = admin;
        return this;
    }

    public GitHubWebhookRepositoryTemplateRepositoryPermissionsBuilder maintain(final Boolean maintain) {
        this.maintain = maintain;
        return this;
    }

    public GitHubWebhookRepositoryTemplateRepositoryPermissionsBuilder push(final Boolean push) {
        this.push = push;
        return this;
    }

    public GitHubWebhookRepositoryTemplateRepositoryPermissionsBuilder triage(final Boolean triage) {
        this.triage = triage;
        return this;
    }

    public GitHubWebhookRepositoryTemplateRepositoryPermissionsBuilder pull(final Boolean pull) {
        this.pull = pull;
        return this;
    }

    public GitHubWebhookRepositoryTemplateRepositoryPermissions build() {
        return new GitHubWebhookRepositoryTemplateRepositoryPermissions(admin, maintain, push, triage, pull);
    }
}
