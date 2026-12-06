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
public final class GitHubWebhookInstallationNewPermissionsAcceptedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private List<GitHubWebhookInstallationCreatedRepository> repositories;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookInstallationNewPermissionsAcceptedEventBuilder() {}

    public static GitHubWebhookInstallationNewPermissionsAcceptedEventBuilder builder() {
        return new GitHubWebhookInstallationNewPermissionsAcceptedEventBuilder();
    }

    public static GitHubWebhookInstallationNewPermissionsAcceptedEventBuilder builder(final GitHubWebhookInstallationNewPermissionsAcceptedEvent from) {
        return new GitHubWebhookInstallationNewPermissionsAcceptedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repositories(from.repositories())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookInstallationNewPermissionsAcceptedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookInstallationNewPermissionsAcceptedEventBuilder installation(final GitHubWebhookInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookInstallationNewPermissionsAcceptedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookInstallationNewPermissionsAcceptedEventBuilder repositories(final List<GitHubWebhookInstallationCreatedRepository> repositories) {
        this.repositories = repositories;
        return this;
    }

    public GitHubWebhookInstallationNewPermissionsAcceptedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookInstallationNewPermissionsAcceptedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookInstallationNewPermissionsAcceptedEvent build() {
        return new GitHubWebhookInstallationNewPermissionsAcceptedEvent(enterprise, installation, organization, repositories, repository, sender);
    }
}
