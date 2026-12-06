package io.github.piotr_janczukowicz.github.webhook.member;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssuesEditedChangesBody;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMemberEditedChangesPermission;

@Generated
public final class GitHubWebhookMemberEditedChangesBuilder {

    private GitHubWebhookIssuesEditedChangesBody oldPermission;
    private GitHubWebhookMemberEditedChangesPermission permission;

    private GitHubWebhookMemberEditedChangesBuilder() {}

    public static GitHubWebhookMemberEditedChangesBuilder builder() {
        return new GitHubWebhookMemberEditedChangesBuilder();
    }

    public static GitHubWebhookMemberEditedChangesBuilder builder(final GitHubWebhookMemberEditedChanges from) {
        return new GitHubWebhookMemberEditedChangesBuilder()
                .oldPermission(from.oldPermission())
                .permission(from.permission());
    }

    public GitHubWebhookMemberEditedChangesBuilder oldPermission(final GitHubWebhookIssuesEditedChangesBody oldPermission) {
        this.oldPermission = oldPermission;
        return this;
    }

    public GitHubWebhookMemberEditedChangesBuilder permission(final GitHubWebhookMemberEditedChangesPermission permission) {
        this.permission = permission;
        return this;
    }

    public GitHubWebhookMemberEditedChanges build() {
        return new GitHubWebhookMemberEditedChanges(oldPermission, permission);
    }
}
