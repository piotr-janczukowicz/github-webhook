package io.github.piotr_janczukowicz.github.webhook.checkrun;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookCheckRunCompletedEventBuilder {

    private GitHubWebhookCheckRun checkRun;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookCheckRunCompletedEventBuilder() {}

    public static GitHubWebhookCheckRunCompletedEventBuilder builder() {
        return new GitHubWebhookCheckRunCompletedEventBuilder();
    }

    public static GitHubWebhookCheckRunCompletedEventBuilder builder(final GitHubWebhookCheckRunCompletedEvent from) {
        return new GitHubWebhookCheckRunCompletedEventBuilder()
                .checkRun(from.checkRun())
                .installation(from.installation())
                .enterprise(from.enterprise())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookCheckRunCompletedEventBuilder checkRun(final GitHubWebhookCheckRun checkRun) {
        this.checkRun = checkRun;
        return this;
    }

    public GitHubWebhookCheckRunCompletedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookCheckRunCompletedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookCheckRunCompletedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookCheckRunCompletedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookCheckRunCompletedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookCheckRunCompletedEvent build() {
        return new GitHubWebhookCheckRunCompletedEvent(checkRun, installation, enterprise, organization, repository, sender);
    }
}
