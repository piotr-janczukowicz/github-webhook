package io.github.piotr_janczukowicz.github.webhook.secretscanningalert;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSecretScanningAlertCreatedAlert;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookSecretScanningAlertAssignedEventBuilder {

    private GitHubWebhookSecretScanningAlertCreatedAlert alert;
    private GitHubWebhookSimpleUser assignee;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookSecretScanningAlertAssignedEventBuilder() {}

    public static GitHubWebhookSecretScanningAlertAssignedEventBuilder builder() {
        return new GitHubWebhookSecretScanningAlertAssignedEventBuilder();
    }

    public static GitHubWebhookSecretScanningAlertAssignedEventBuilder builder(final GitHubWebhookSecretScanningAlertAssignedEvent from) {
        return new GitHubWebhookSecretScanningAlertAssignedEventBuilder()
                .alert(from.alert())
                .assignee(from.assignee())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookSecretScanningAlertAssignedEventBuilder alert(final GitHubWebhookSecretScanningAlertCreatedAlert alert) {
        this.alert = alert;
        return this;
    }

    public GitHubWebhookSecretScanningAlertAssignedEventBuilder assignee(final GitHubWebhookSimpleUser assignee) {
        this.assignee = assignee;
        return this;
    }

    public GitHubWebhookSecretScanningAlertAssignedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookSecretScanningAlertAssignedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookSecretScanningAlertAssignedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookSecretScanningAlertAssignedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookSecretScanningAlertAssignedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookSecretScanningAlertAssignedEvent build() {
        return new GitHubWebhookSecretScanningAlertAssignedEvent(alert, assignee, enterprise, installation, organization, repository, sender);
    }
}
