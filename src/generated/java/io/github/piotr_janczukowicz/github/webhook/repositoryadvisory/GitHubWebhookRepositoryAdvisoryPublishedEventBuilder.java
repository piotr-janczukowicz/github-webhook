package io.github.piotr_janczukowicz.github.webhook.repositoryadvisory;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookRepositoryAdvisoryPublishedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisory repositoryAdvisory;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookRepositoryAdvisoryPublishedEventBuilder() {}

    public static GitHubWebhookRepositoryAdvisoryPublishedEventBuilder builder() {
        return new GitHubWebhookRepositoryAdvisoryPublishedEventBuilder();
    }

    public static GitHubWebhookRepositoryAdvisoryPublishedEventBuilder builder(final GitHubWebhookRepositoryAdvisoryPublishedEvent from) {
        return new GitHubWebhookRepositoryAdvisoryPublishedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .repositoryAdvisory(from.repositoryAdvisory())
                .sender(from.sender());
    }

    public GitHubWebhookRepositoryAdvisoryPublishedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookRepositoryAdvisoryPublishedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookRepositoryAdvisoryPublishedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookRepositoryAdvisoryPublishedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookRepositoryAdvisoryPublishedEventBuilder repositoryAdvisory(final GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisory repositoryAdvisory) {
        this.repositoryAdvisory = repositoryAdvisory;
        return this;
    }

    public GitHubWebhookRepositoryAdvisoryPublishedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookRepositoryAdvisoryPublishedEvent build() {
        return new GitHubWebhookRepositoryAdvisoryPublishedEvent(enterprise, installation, organization, repository, repositoryAdvisory, sender);
    }
}
