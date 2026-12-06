package io.github.piotr_janczukowicz.github.webhook.dependabotalert;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookDependabotAlertAssigneesChangedEventBuilder {

    private GitHubWebhookDependabotAlertFixedAlert alert;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookDependabotAlertAssigneesChangedEventBuilder() {}

    public static GitHubWebhookDependabotAlertAssigneesChangedEventBuilder builder() {
        return new GitHubWebhookDependabotAlertAssigneesChangedEventBuilder();
    }

    public static GitHubWebhookDependabotAlertAssigneesChangedEventBuilder builder(final GitHubWebhookDependabotAlertAssigneesChangedEvent from) {
        return new GitHubWebhookDependabotAlertAssigneesChangedEventBuilder()
                .alert(from.alert())
                .installation(from.installation())
                .organization(from.organization())
                .enterprise(from.enterprise())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookDependabotAlertAssigneesChangedEventBuilder alert(final GitHubWebhookDependabotAlertFixedAlert alert) {
        this.alert = alert;
        return this;
    }

    public GitHubWebhookDependabotAlertAssigneesChangedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookDependabotAlertAssigneesChangedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookDependabotAlertAssigneesChangedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookDependabotAlertAssigneesChangedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookDependabotAlertAssigneesChangedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookDependabotAlertAssigneesChangedEvent build() {
        return new GitHubWebhookDependabotAlertAssigneesChangedEvent(alert, installation, organization, enterprise, repository, sender);
    }
}
