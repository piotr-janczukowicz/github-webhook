package io.github.piotr_janczukowicz.github.webhook.member;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookMemberAddedChangesPermissionBuilder {

    private GitHubWebhookMemberAddedChangesPermissionTo to;

    private GitHubWebhookMemberAddedChangesPermissionBuilder() {}

    public static GitHubWebhookMemberAddedChangesPermissionBuilder builder() {
        return new GitHubWebhookMemberAddedChangesPermissionBuilder();
    }

    public static GitHubWebhookMemberAddedChangesPermissionBuilder builder(final GitHubWebhookMemberAddedChangesPermission from) {
        return new GitHubWebhookMemberAddedChangesPermissionBuilder()
                .to(from.to());
    }

    public GitHubWebhookMemberAddedChangesPermissionBuilder to(final GitHubWebhookMemberAddedChangesPermissionTo to) {
        this.to = to;
        return this;
    }

    public GitHubWebhookMemberAddedChangesPermission build() {
        return new GitHubWebhookMemberAddedChangesPermission(to);
    }
}
