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
public final class GitHubWebhookInstallationSuspendEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private List<GitHubWebhookInstallationCreatedRepository> repositories;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookInstallationSuspendEventBuilder() {}

    public static GitHubWebhookInstallationSuspendEventBuilder builder() {
        return new GitHubWebhookInstallationSuspendEventBuilder();
    }

    public static GitHubWebhookInstallationSuspendEventBuilder builder(final GitHubWebhookInstallationSuspendEvent from) {
        return new GitHubWebhookInstallationSuspendEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repositories(from.repositories())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookInstallationSuspendEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookInstallationSuspendEventBuilder installation(final GitHubWebhookInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookInstallationSuspendEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookInstallationSuspendEventBuilder repositories(final List<GitHubWebhookInstallationCreatedRepository> repositories) {
        this.repositories = repositories;
        return this;
    }

    public GitHubWebhookInstallationSuspendEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookInstallationSuspendEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookInstallationSuspendEvent build() {
        return new GitHubWebhookInstallationSuspendEvent(enterprise, installation, organization, repositories, repository, sender);
    }
}
