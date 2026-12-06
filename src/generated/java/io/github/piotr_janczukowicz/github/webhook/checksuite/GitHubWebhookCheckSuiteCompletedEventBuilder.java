package io.github.piotr_janczukowicz.github.webhook.checksuite;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookCheckSuiteCompletedEventBuilder {

    private GitHubWebhookCheckSuiteCompletedCheckSuite checkSuite;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookCheckSuiteCompletedEventBuilder() {}

    public static GitHubWebhookCheckSuiteCompletedEventBuilder builder() {
        return new GitHubWebhookCheckSuiteCompletedEventBuilder();
    }

    public static GitHubWebhookCheckSuiteCompletedEventBuilder builder(final GitHubWebhookCheckSuiteCompletedEvent from) {
        return new GitHubWebhookCheckSuiteCompletedEventBuilder()
                .checkSuite(from.checkSuite())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookCheckSuiteCompletedEventBuilder checkSuite(final GitHubWebhookCheckSuiteCompletedCheckSuite checkSuite) {
        this.checkSuite = checkSuite;
        return this;
    }

    public GitHubWebhookCheckSuiteCompletedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookCheckSuiteCompletedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookCheckSuiteCompletedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookCheckSuiteCompletedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookCheckSuiteCompletedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookCheckSuiteCompletedEvent build() {
        return new GitHubWebhookCheckSuiteCompletedEvent(checkSuite, enterprise, installation, organization, repository, sender);
    }
}
