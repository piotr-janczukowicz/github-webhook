package io.github.piotr_janczukowicz.github.webhook.installation;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookInstallationCreatedRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.util.List;

@Generated
public final class GitHubWebhookInstallationDeletedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private List<GitHubWebhookInstallationCreatedRepository> repositories;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookInstallationDeletedEventBuilder() {}

    public static GitHubWebhookInstallationDeletedEventBuilder builder() {
        return new GitHubWebhookInstallationDeletedEventBuilder();
    }

    public static GitHubWebhookInstallationDeletedEventBuilder builder(final GitHubWebhookInstallationDeletedEvent from) {
        return new GitHubWebhookInstallationDeletedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repositories(from.repositories())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookInstallationDeletedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookInstallationDeletedEventBuilder installation(final GitHubWebhookInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookInstallationDeletedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookInstallationDeletedEventBuilder repositories(final List<GitHubWebhookInstallationCreatedRepository> repositories) {
        this.repositories = repositories;
        return this;
    }

    public GitHubWebhookInstallationDeletedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookInstallationDeletedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookInstallationDeletedEvent build() {
        return new GitHubWebhookInstallationDeletedEvent(enterprise, installation, organization, repositories, repository, sender);
    }
}
