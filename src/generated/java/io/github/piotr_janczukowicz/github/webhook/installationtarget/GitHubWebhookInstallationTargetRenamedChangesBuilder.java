package io.github.piotr_janczukowicz.github.webhook.installationtarget;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssuesEditedChangesBody;

@Generated
public final class GitHubWebhookInstallationTargetRenamedChangesBuilder {

    private GitHubWebhookIssuesEditedChangesBody login;
    private GitHubWebhookIssuesEditedChangesBody slug;

    private GitHubWebhookInstallationTargetRenamedChangesBuilder() {}

    public static GitHubWebhookInstallationTargetRenamedChangesBuilder builder() {
        return new GitHubWebhookInstallationTargetRenamedChangesBuilder();
    }

    public static GitHubWebhookInstallationTargetRenamedChangesBuilder builder(final GitHubWebhookInstallationTargetRenamedChanges from) {
        return new GitHubWebhookInstallationTargetRenamedChangesBuilder()
                .login(from.login())
                .slug(from.slug());
    }

    public GitHubWebhookInstallationTargetRenamedChangesBuilder login(final GitHubWebhookIssuesEditedChangesBody login) {
        this.login = login;
        return this;
    }

    public GitHubWebhookInstallationTargetRenamedChangesBuilder slug(final GitHubWebhookIssuesEditedChangesBody slug) {
        this.slug = slug;
        return this;
    }

    public GitHubWebhookInstallationTargetRenamedChanges build() {
        return new GitHubWebhookInstallationTargetRenamedChanges(login, slug);
    }
}
