package io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookSecretScanningPublicMonitoringAlertDismissedEventBuilder {

    private GitHubWebhookPublicMonitoringAlertWebhook alert;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookSecretScanningPublicMonitoringAlertDismissedEventBuilder() {}

    public static GitHubWebhookSecretScanningPublicMonitoringAlertDismissedEventBuilder builder() {
        return new GitHubWebhookSecretScanningPublicMonitoringAlertDismissedEventBuilder();
    }

    public static GitHubWebhookSecretScanningPublicMonitoringAlertDismissedEventBuilder builder(final GitHubWebhookSecretScanningPublicMonitoringAlertDismissedEvent from) {
        return new GitHubWebhookSecretScanningPublicMonitoringAlertDismissedEventBuilder()
                .alert(from.alert())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookSecretScanningPublicMonitoringAlertDismissedEventBuilder alert(final GitHubWebhookPublicMonitoringAlertWebhook alert) {
        this.alert = alert;
        return this;
    }

    public GitHubWebhookSecretScanningPublicMonitoringAlertDismissedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookSecretScanningPublicMonitoringAlertDismissedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookSecretScanningPublicMonitoringAlertDismissedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookSecretScanningPublicMonitoringAlertDismissedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookSecretScanningPublicMonitoringAlertDismissedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookSecretScanningPublicMonitoringAlertDismissedEvent build() {
        return new GitHubWebhookSecretScanningPublicMonitoringAlertDismissedEvent(alert, enterprise, installation, organization, repository, sender);
    }
}
