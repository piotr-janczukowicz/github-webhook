package io.github.piotr_janczukowicz.github.webhook.dependabotalert;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookDependabotAlertCreatedEventBuilder {

    private GitHubWebhookDependabotAlertFixedAlert alert;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookDependabotAlertCreatedEventBuilder() {}

    public static GitHubWebhookDependabotAlertCreatedEventBuilder builder() {
        return new GitHubWebhookDependabotAlertCreatedEventBuilder();
    }

    public static GitHubWebhookDependabotAlertCreatedEventBuilder builder(final GitHubWebhookDependabotAlertCreatedEvent from) {
        return new GitHubWebhookDependabotAlertCreatedEventBuilder()
                .alert(from.alert())
                .installation(from.installation())
                .organization(from.organization())
                .enterprise(from.enterprise())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookDependabotAlertCreatedEventBuilder alert(final GitHubWebhookDependabotAlertFixedAlert alert) {
        this.alert = alert;
        return this;
    }

    public GitHubWebhookDependabotAlertCreatedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookDependabotAlertCreatedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookDependabotAlertCreatedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookDependabotAlertCreatedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookDependabotAlertCreatedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookDependabotAlertCreatedEvent build() {
        return new GitHubWebhookDependabotAlertCreatedEvent(alert, installation, organization, enterprise, repository, sender);
    }
}
