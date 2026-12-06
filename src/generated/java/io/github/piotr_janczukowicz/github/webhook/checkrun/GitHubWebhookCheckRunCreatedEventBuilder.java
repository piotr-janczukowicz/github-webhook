package io.github.piotr_janczukowicz.github.webhook.checkrun;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookCheckRunCreatedEventBuilder {

    private GitHubWebhookCheckRun checkRun;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookCheckRunCreatedEventBuilder() {}

    public static GitHubWebhookCheckRunCreatedEventBuilder builder() {
        return new GitHubWebhookCheckRunCreatedEventBuilder();
    }

    public static GitHubWebhookCheckRunCreatedEventBuilder builder(final GitHubWebhookCheckRunCreatedEvent from) {
        return new GitHubWebhookCheckRunCreatedEventBuilder()
                .checkRun(from.checkRun())
                .installation(from.installation())
                .enterprise(from.enterprise())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookCheckRunCreatedEventBuilder checkRun(final GitHubWebhookCheckRun checkRun) {
        this.checkRun = checkRun;
        return this;
    }

    public GitHubWebhookCheckRunCreatedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookCheckRunCreatedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookCheckRunCreatedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookCheckRunCreatedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookCheckRunCreatedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookCheckRunCreatedEvent build() {
        return new GitHubWebhookCheckRunCreatedEvent(checkRun, installation, enterprise, organization, repository, sender);
    }
}
