package io.github.piotr_janczukowicz.github.webhook.dependabotalert;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookDependabotAlertWithdrawnEventBuilder {

    private GitHubWebhookDependabotAlertWithdrawnAlert alert;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookDependabotAlertWithdrawnEventBuilder() {}

    public static GitHubWebhookDependabotAlertWithdrawnEventBuilder builder() {
        return new GitHubWebhookDependabotAlertWithdrawnEventBuilder();
    }

    public static GitHubWebhookDependabotAlertWithdrawnEventBuilder builder(final GitHubWebhookDependabotAlertWithdrawnEvent from) {
        return new GitHubWebhookDependabotAlertWithdrawnEventBuilder()
                .alert(from.alert())
                .installation(from.installation())
                .organization(from.organization())
                .enterprise(from.enterprise())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookDependabotAlertWithdrawnEventBuilder alert(final GitHubWebhookDependabotAlertWithdrawnAlert alert) {
        this.alert = alert;
        return this;
    }

    public GitHubWebhookDependabotAlertWithdrawnEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookDependabotAlertWithdrawnEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookDependabotAlertWithdrawnEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookDependabotAlertWithdrawnEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookDependabotAlertWithdrawnEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookDependabotAlertWithdrawnEvent build() {
        return new GitHubWebhookDependabotAlertWithdrawnEvent(alert, installation, organization, enterprise, repository, sender);
    }
}
