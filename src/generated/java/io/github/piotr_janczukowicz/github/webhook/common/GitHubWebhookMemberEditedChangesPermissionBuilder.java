package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookMemberEditedChangesPermissionBuilder {

    private String from;
    private String to;

    private GitHubWebhookMemberEditedChangesPermissionBuilder() {}

    public static GitHubWebhookMemberEditedChangesPermissionBuilder builder() {
        return new GitHubWebhookMemberEditedChangesPermissionBuilder();
    }

    public static GitHubWebhookMemberEditedChangesPermissionBuilder builder(final GitHubWebhookMemberEditedChangesPermission source) {
        return new GitHubWebhookMemberEditedChangesPermissionBuilder()
                .from(source.from())
                .to(source.to());
    }

    public GitHubWebhookMemberEditedChangesPermissionBuilder from(final String from) {
        this.from = from;
        return this;
    }

    public GitHubWebhookMemberEditedChangesPermissionBuilder to(final String to) {
        this.to = to;
        return this;
    }

    public GitHubWebhookMemberEditedChangesPermission build() {
        return new GitHubWebhookMemberEditedChangesPermission(from, to);
    }
}
