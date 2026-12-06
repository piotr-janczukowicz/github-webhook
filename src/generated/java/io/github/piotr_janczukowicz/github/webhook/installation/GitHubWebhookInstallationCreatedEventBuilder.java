package io.github.piotr_janczukowicz.github.webhook.installation;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookInstallationCreatedRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.util.List;

@Generated
public final class GitHubWebhookInstallationCreatedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private List<GitHubWebhookInstallationCreatedRepository> repositories;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookUser requester;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookInstallationCreatedEventBuilder() {}

    public static GitHubWebhookInstallationCreatedEventBuilder builder() {
        return new GitHubWebhookInstallationCreatedEventBuilder();
    }

    public static GitHubWebhookInstallationCreatedEventBuilder builder(final GitHubWebhookInstallationCreatedEvent from) {
        return new GitHubWebhookInstallationCreatedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repositories(from.repositories())
                .repository(from.repository())
                .requester(from.requester())
                .sender(from.sender());
    }

    public GitHubWebhookInstallationCreatedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookInstallationCreatedEventBuilder installation(final GitHubWebhookInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookInstallationCreatedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookInstallationCreatedEventBuilder repositories(final List<GitHubWebhookInstallationCreatedRepository> repositories) {
        this.repositories = repositories;
        return this;
    }

    public GitHubWebhookInstallationCreatedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookInstallationCreatedEventBuilder requester(final GitHubWebhookUser requester) {
        this.requester = requester;
        return this;
    }

    public GitHubWebhookInstallationCreatedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookInstallationCreatedEvent build() {
        return new GitHubWebhookInstallationCreatedEvent(enterprise, installation, organization, repositories, repository, requester, sender);
    }
}
