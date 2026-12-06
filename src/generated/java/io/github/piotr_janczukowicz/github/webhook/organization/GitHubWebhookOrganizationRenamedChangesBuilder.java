package io.github.piotr_janczukowicz.github.webhook.organization;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookProjectCardEditedChangesNote;

@Generated
public final class GitHubWebhookOrganizationRenamedChangesBuilder {

    private GitHubWebhookProjectCardEditedChangesNote login;

    private GitHubWebhookOrganizationRenamedChangesBuilder() {}

    public static GitHubWebhookOrganizationRenamedChangesBuilder builder() {
        return new GitHubWebhookOrganizationRenamedChangesBuilder();
    }

    public static GitHubWebhookOrganizationRenamedChangesBuilder builder(final GitHubWebhookOrganizationRenamedChanges from) {
        return new GitHubWebhookOrganizationRenamedChangesBuilder()
                .login(from.login());
    }

    public GitHubWebhookOrganizationRenamedChangesBuilder login(final GitHubWebhookProjectCardEditedChangesNote login) {
        this.login = login;
        return this;
    }

    public GitHubWebhookOrganizationRenamedChanges build() {
        return new GitHubWebhookOrganizationRenamedChanges(login);
    }
}
