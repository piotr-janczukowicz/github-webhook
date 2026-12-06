package io.github.piotr_janczukowicz.github.webhook.repositoryimport;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookRepositoryImportEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;
    private GitHubWebhookRepositoryImportStatus status;

    private GitHubWebhookRepositoryImportEventBuilder() {}

    public static GitHubWebhookRepositoryImportEventBuilder builder() {
        return new GitHubWebhookRepositoryImportEventBuilder();
    }

    public static GitHubWebhookRepositoryImportEventBuilder builder(final GitHubWebhookRepositoryImportEvent from) {
        return new GitHubWebhookRepositoryImportEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender())
                .status(from.status());
    }

    public GitHubWebhookRepositoryImportEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookRepositoryImportEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookRepositoryImportEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookRepositoryImportEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookRepositoryImportEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookRepositoryImportEventBuilder status(final GitHubWebhookRepositoryImportStatus status) {
        this.status = status;
        return this;
    }

    public GitHubWebhookRepositoryImportEvent build() {
        return new GitHubWebhookRepositoryImportEvent(enterprise, installation, organization, repository, sender, status);
    }
}
