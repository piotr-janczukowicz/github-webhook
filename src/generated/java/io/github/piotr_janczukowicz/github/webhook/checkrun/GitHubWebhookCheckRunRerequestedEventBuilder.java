package io.github.piotr_janczukowicz.github.webhook.checkrun;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookCheckRunRerequestedEventBuilder {

    private GitHubWebhookCheckRun checkRun;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookCheckRunRerequestedEventBuilder() {}

    public static GitHubWebhookCheckRunRerequestedEventBuilder builder() {
        return new GitHubWebhookCheckRunRerequestedEventBuilder();
    }

    public static GitHubWebhookCheckRunRerequestedEventBuilder builder(final GitHubWebhookCheckRunRerequestedEvent from) {
        return new GitHubWebhookCheckRunRerequestedEventBuilder()
                .checkRun(from.checkRun())
                .installation(from.installation())
                .enterprise(from.enterprise())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookCheckRunRerequestedEventBuilder checkRun(final GitHubWebhookCheckRun checkRun) {
        this.checkRun = checkRun;
        return this;
    }

    public GitHubWebhookCheckRunRerequestedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookCheckRunRerequestedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookCheckRunRerequestedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookCheckRunRerequestedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookCheckRunRerequestedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookCheckRunRerequestedEvent build() {
        return new GitHubWebhookCheckRunRerequestedEvent(checkRun, installation, enterprise, organization, repository, sender);
    }
}
