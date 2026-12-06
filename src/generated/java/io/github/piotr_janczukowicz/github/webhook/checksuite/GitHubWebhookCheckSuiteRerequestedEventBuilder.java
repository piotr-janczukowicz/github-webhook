package io.github.piotr_janczukowicz.github.webhook.checksuite;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookCheckSuiteRerequestedEventBuilder {

    private GitHubWebhookCheckSuiteRerequestedCheckSuite checkSuite;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookCheckSuiteRerequestedEventBuilder() {}

    public static GitHubWebhookCheckSuiteRerequestedEventBuilder builder() {
        return new GitHubWebhookCheckSuiteRerequestedEventBuilder();
    }

    public static GitHubWebhookCheckSuiteRerequestedEventBuilder builder(final GitHubWebhookCheckSuiteRerequestedEvent from) {
        return new GitHubWebhookCheckSuiteRerequestedEventBuilder()
                .checkSuite(from.checkSuite())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookCheckSuiteRerequestedEventBuilder checkSuite(final GitHubWebhookCheckSuiteRerequestedCheckSuite checkSuite) {
        this.checkSuite = checkSuite;
        return this;
    }

    public GitHubWebhookCheckSuiteRerequestedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookCheckSuiteRerequestedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookCheckSuiteRerequestedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookCheckSuiteRerequestedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookCheckSuiteRerequestedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookCheckSuiteRerequestedEvent build() {
        return new GitHubWebhookCheckSuiteRerequestedEvent(checkSuite, enterprise, installation, organization, repository, sender);
    }
}
