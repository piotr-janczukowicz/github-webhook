package io.github.piotr_janczukowicz.github.webhook.installationrepositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookInstallationCreatedRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookInstallationRepositorySelection;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.util.List;

@Generated
public final class GitHubWebhookInstallationRepositoriesAddedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private List<GitHubWebhookInstallationCreatedRepository> repositoriesAdded;
    private List<GitHubWebhookInstallationRepositoriesAddedRepositoriesRemoved> repositoriesRemoved;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookInstallationRepositorySelection repositorySelection;
    private GitHubWebhookUser requester;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookInstallationRepositoriesAddedEventBuilder() {}

    public static GitHubWebhookInstallationRepositoriesAddedEventBuilder builder() {
        return new GitHubWebhookInstallationRepositoriesAddedEventBuilder();
    }

    public static GitHubWebhookInstallationRepositoriesAddedEventBuilder builder(final GitHubWebhookInstallationRepositoriesAddedEvent from) {
        return new GitHubWebhookInstallationRepositoriesAddedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repositoriesAdded(from.repositoriesAdded())
                .repositoriesRemoved(from.repositoriesRemoved())
                .repository(from.repository())
                .repositorySelection(from.repositorySelection())
                .requester(from.requester())
                .sender(from.sender());
    }

    public GitHubWebhookInstallationRepositoriesAddedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookInstallationRepositoriesAddedEventBuilder installation(final GitHubWebhookInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookInstallationRepositoriesAddedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookInstallationRepositoriesAddedEventBuilder repositoriesAdded(final List<GitHubWebhookInstallationCreatedRepository> repositoriesAdded) {
        this.repositoriesAdded = repositoriesAdded;
        return this;
    }

    public GitHubWebhookInstallationRepositoriesAddedEventBuilder repositoriesRemoved(final List<GitHubWebhookInstallationRepositoriesAddedRepositoriesRemoved> repositoriesRemoved) {
        this.repositoriesRemoved = repositoriesRemoved;
        return this;
    }

    public GitHubWebhookInstallationRepositoriesAddedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookInstallationRepositoriesAddedEventBuilder repositorySelection(final GitHubWebhookInstallationRepositorySelection repositorySelection) {
        this.repositorySelection = repositorySelection;
        return this;
    }

    public GitHubWebhookInstallationRepositoriesAddedEventBuilder requester(final GitHubWebhookUser requester) {
        this.requester = requester;
        return this;
    }

    public GitHubWebhookInstallationRepositoriesAddedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookInstallationRepositoriesAddedEvent build() {
        return new GitHubWebhookInstallationRepositoriesAddedEvent(enterprise, installation, organization, repositoriesAdded, repositoriesRemoved, repository, repositorySelection, requester, sender);
    }
}
