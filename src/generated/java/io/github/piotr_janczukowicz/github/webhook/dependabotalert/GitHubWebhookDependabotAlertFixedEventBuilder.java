package io.github.piotr_janczukowicz.github.webhook.dependabotalert;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookDependabotAlertFixedEventBuilder {

    private GitHubWebhookDependabotAlertFixedAlert alert;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookDependabotAlertFixedEventBuilder() {}

    public static GitHubWebhookDependabotAlertFixedEventBuilder builder() {
        return new GitHubWebhookDependabotAlertFixedEventBuilder();
    }

    public static GitHubWebhookDependabotAlertFixedEventBuilder builder(final GitHubWebhookDependabotAlertFixedEvent from) {
        return new GitHubWebhookDependabotAlertFixedEventBuilder()
                .alert(from.alert())
                .installation(from.installation())
                .organization(from.organization())
                .enterprise(from.enterprise())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookDependabotAlertFixedEventBuilder alert(final GitHubWebhookDependabotAlertFixedAlert alert) {
        this.alert = alert;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedEvent build() {
        return new GitHubWebhookDependabotAlertFixedEvent(alert, installation, organization, enterprise, repository, sender);
    }
}
