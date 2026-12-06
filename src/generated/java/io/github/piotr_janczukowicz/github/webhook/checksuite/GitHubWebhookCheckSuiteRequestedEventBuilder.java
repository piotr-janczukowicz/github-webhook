package io.github.piotr_janczukowicz.github.webhook.checksuite;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookCheckSuiteRequestedEventBuilder {

    private GitHubWebhookCheckSuiteRequestedCheckSuite checkSuite;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookCheckSuiteRequestedEventBuilder() {}

    public static GitHubWebhookCheckSuiteRequestedEventBuilder builder() {
        return new GitHubWebhookCheckSuiteRequestedEventBuilder();
    }

    public static GitHubWebhookCheckSuiteRequestedEventBuilder builder(final GitHubWebhookCheckSuiteRequestedEvent from) {
        return new GitHubWebhookCheckSuiteRequestedEventBuilder()
                .checkSuite(from.checkSuite())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookCheckSuiteRequestedEventBuilder checkSuite(final GitHubWebhookCheckSuiteRequestedCheckSuite checkSuite) {
        this.checkSuite = checkSuite;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedEvent build() {
        return new GitHubWebhookCheckSuiteRequestedEvent(checkSuite, enterprise, installation, organization, repository, sender);
    }
}
