package io.github.piotr_janczukowicz.github.webhook.repositoryadvisory;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookRepositoryAdvisoryReportedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisory repositoryAdvisory;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookRepositoryAdvisoryReportedEventBuilder() {}

    public static GitHubWebhookRepositoryAdvisoryReportedEventBuilder builder() {
        return new GitHubWebhookRepositoryAdvisoryReportedEventBuilder();
    }

    public static GitHubWebhookRepositoryAdvisoryReportedEventBuilder builder(final GitHubWebhookRepositoryAdvisoryReportedEvent from) {
        return new GitHubWebhookRepositoryAdvisoryReportedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .repositoryAdvisory(from.repositoryAdvisory())
                .sender(from.sender());
    }

    public GitHubWebhookRepositoryAdvisoryReportedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookRepositoryAdvisoryReportedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookRepositoryAdvisoryReportedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookRepositoryAdvisoryReportedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookRepositoryAdvisoryReportedEventBuilder repositoryAdvisory(final GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisory repositoryAdvisory) {
        this.repositoryAdvisory = repositoryAdvisory;
        return this;
    }

    public GitHubWebhookRepositoryAdvisoryReportedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookRepositoryAdvisoryReportedEvent build() {
        return new GitHubWebhookRepositoryAdvisoryReportedEvent(enterprise, installation, organization, repository, repositoryAdvisory, sender);
    }
}
