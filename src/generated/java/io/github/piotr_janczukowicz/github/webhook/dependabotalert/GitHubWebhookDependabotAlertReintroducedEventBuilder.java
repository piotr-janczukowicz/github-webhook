package io.github.piotr_janczukowicz.github.webhook.dependabotalert;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookDependabotAlertReintroducedEventBuilder {

    private GitHubWebhookDependabotAlertFixedAlert alert;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookDependabotAlertReintroducedEventBuilder() {}

    public static GitHubWebhookDependabotAlertReintroducedEventBuilder builder() {
        return new GitHubWebhookDependabotAlertReintroducedEventBuilder();
    }

    public static GitHubWebhookDependabotAlertReintroducedEventBuilder builder(final GitHubWebhookDependabotAlertReintroducedEvent from) {
        return new GitHubWebhookDependabotAlertReintroducedEventBuilder()
                .alert(from.alert())
                .installation(from.installation())
                .organization(from.organization())
                .enterprise(from.enterprise())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookDependabotAlertReintroducedEventBuilder alert(final GitHubWebhookDependabotAlertFixedAlert alert) {
        this.alert = alert;
        return this;
    }

    public GitHubWebhookDependabotAlertReintroducedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookDependabotAlertReintroducedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookDependabotAlertReintroducedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookDependabotAlertReintroducedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookDependabotAlertReintroducedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookDependabotAlertReintroducedEvent build() {
        return new GitHubWebhookDependabotAlertReintroducedEvent(alert, installation, organization, enterprise, repository, sender);
    }
}
