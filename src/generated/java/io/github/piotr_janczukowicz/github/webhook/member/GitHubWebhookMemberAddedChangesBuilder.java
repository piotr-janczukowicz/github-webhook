package io.github.piotr_janczukowicz.github.webhook.member;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookMemberAddedChangesBuilder {

    private GitHubWebhookMemberAddedChangesPermission permission;
    private GitHubWebhookMemberAddedChangesRoleName roleName;

    private GitHubWebhookMemberAddedChangesBuilder() {}

    public static GitHubWebhookMemberAddedChangesBuilder builder() {
        return new GitHubWebhookMemberAddedChangesBuilder();
    }

    public static GitHubWebhookMemberAddedChangesBuilder builder(final GitHubWebhookMemberAddedChanges from) {
        return new GitHubWebhookMemberAddedChangesBuilder()
                .permission(from.permission())
                .roleName(from.roleName());
    }

    public GitHubWebhookMemberAddedChangesBuilder permission(final GitHubWebhookMemberAddedChangesPermission permission) {
        this.permission = permission;
        return this;
    }

    public GitHubWebhookMemberAddedChangesBuilder roleName(final GitHubWebhookMemberAddedChangesRoleName roleName) {
        this.roleName = roleName;
        return this;
    }

    public GitHubWebhookMemberAddedChanges build() {
        return new GitHubWebhookMemberAddedChanges(permission, roleName);
    }
}
