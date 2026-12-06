package io.github.piotr_janczukowicz.github.webhook.member;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookMemberAddedChangesRoleNameBuilder {

    private String to;

    private GitHubWebhookMemberAddedChangesRoleNameBuilder() {}

    public static GitHubWebhookMemberAddedChangesRoleNameBuilder builder() {
        return new GitHubWebhookMemberAddedChangesRoleNameBuilder();
    }

    public static GitHubWebhookMemberAddedChangesRoleNameBuilder builder(final GitHubWebhookMemberAddedChangesRoleName from) {
        return new GitHubWebhookMemberAddedChangesRoleNameBuilder()
                .to(from.to());
    }

    public GitHubWebhookMemberAddedChangesRoleNameBuilder to(final String to) {
        this.to = to;
        return this;
    }

    public GitHubWebhookMemberAddedChangesRoleName build() {
        return new GitHubWebhookMemberAddedChangesRoleName(to);
    }
}
