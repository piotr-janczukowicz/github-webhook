package io.github.piotr_janczukowicz.github.webhook.dependabotalert;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookDependabotAlertDismissedEventBuilder {

    private GitHubWebhookDependabotAlertFixedAlert alert;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookDependabotAlertDismissedEventBuilder() {}

    public static GitHubWebhookDependabotAlertDismissedEventBuilder builder() {
        return new GitHubWebhookDependabotAlertDismissedEventBuilder();
    }

    public static GitHubWebhookDependabotAlertDismissedEventBuilder builder(final GitHubWebhookDependabotAlertDismissedEvent from) {
        return new GitHubWebhookDependabotAlertDismissedEventBuilder()
                .alert(from.alert())
                .installation(from.installation())
                .organization(from.organization())
                .enterprise(from.enterprise())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookDependabotAlertDismissedEventBuilder alert(final GitHubWebhookDependabotAlertFixedAlert alert) {
        this.alert = alert;
        return this;
    }

    public GitHubWebhookDependabotAlertDismissedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookDependabotAlertDismissedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookDependabotAlertDismissedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookDependabotAlertDismissedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookDependabotAlertDismissedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookDependabotAlertDismissedEvent build() {
        return new GitHubWebhookDependabotAlertDismissedEvent(alert, installation, organization, enterprise, repository, sender);
    }
}
