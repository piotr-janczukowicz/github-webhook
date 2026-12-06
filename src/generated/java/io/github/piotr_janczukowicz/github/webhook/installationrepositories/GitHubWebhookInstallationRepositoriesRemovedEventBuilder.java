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
public final class GitHubWebhookInstallationRepositoriesRemovedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private List<GitHubWebhookInstallationCreatedRepository> repositoriesAdded;
    private List<GitHubWebhookInstallationCreatedRepository> repositoriesRemoved;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookInstallationRepositorySelection repositorySelection;
    private GitHubWebhookUser requester;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookInstallationRepositoriesRemovedEventBuilder() {}

    public static GitHubWebhookInstallationRepositoriesRemovedEventBuilder builder() {
        return new GitHubWebhookInstallationRepositoriesRemovedEventBuilder();
    }

    public static GitHubWebhookInstallationRepositoriesRemovedEventBuilder builder(final GitHubWebhookInstallationRepositoriesRemovedEvent from) {
        return new GitHubWebhookInstallationRepositoriesRemovedEventBuilder()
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

    public GitHubWebhookInstallationRepositoriesRemovedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookInstallationRepositoriesRemovedEventBuilder installation(final GitHubWebhookInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookInstallationRepositoriesRemovedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookInstallationRepositoriesRemovedEventBuilder repositoriesAdded(final List<GitHubWebhookInstallationCreatedRepository> repositoriesAdded) {
        this.repositoriesAdded = repositoriesAdded;
        return this;
    }

    public GitHubWebhookInstallationRepositoriesRemovedEventBuilder repositoriesRemoved(final List<GitHubWebhookInstallationCreatedRepository> repositoriesRemoved) {
        this.repositoriesRemoved = repositoriesRemoved;
        return this;
    }

    public GitHubWebhookInstallationRepositoriesRemovedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookInstallationRepositoriesRemovedEventBuilder repositorySelection(final GitHubWebhookInstallationRepositorySelection repositorySelection) {
        this.repositorySelection = repositorySelection;
        return this;
    }

    public GitHubWebhookInstallationRepositoriesRemovedEventBuilder requester(final GitHubWebhookUser requester) {
        this.requester = requester;
        return this;
    }

    public GitHubWebhookInstallationRepositoriesRemovedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookInstallationRepositoriesRemovedEvent build() {
        return new GitHubWebhookInstallationRepositoriesRemovedEvent(enterprise, installation, organization, repositoriesAdded, repositoriesRemoved, repository, repositorySelection, requester, sender);
    }
}
