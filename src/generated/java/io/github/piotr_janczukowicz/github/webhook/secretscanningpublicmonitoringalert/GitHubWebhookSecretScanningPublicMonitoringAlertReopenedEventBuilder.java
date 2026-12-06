package io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookSecretScanningPublicMonitoringAlertReopenedEventBuilder {

    private GitHubWebhookPublicMonitoringAlertWebhook alert;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookSecretScanningPublicMonitoringAlertReopenedEventBuilder() {}

    public static GitHubWebhookSecretScanningPublicMonitoringAlertReopenedEventBuilder builder() {
        return new GitHubWebhookSecretScanningPublicMonitoringAlertReopenedEventBuilder();
    }

    public static GitHubWebhookSecretScanningPublicMonitoringAlertReopenedEventBuilder builder(final GitHubWebhookSecretScanningPublicMonitoringAlertReopenedEvent from) {
        return new GitHubWebhookSecretScanningPublicMonitoringAlertReopenedEventBuilder()
                .alert(from.alert())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookSecretScanningPublicMonitoringAlertReopenedEventBuilder alert(final GitHubWebhookPublicMonitoringAlertWebhook alert) {
        this.alert = alert;
        return this;
    }

    public GitHubWebhookSecretScanningPublicMonitoringAlertReopenedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookSecretScanningPublicMonitoringAlertReopenedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookSecretScanningPublicMonitoringAlertReopenedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookSecretScanningPublicMonitoringAlertReopenedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookSecretScanningPublicMonitoringAlertReopenedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookSecretScanningPublicMonitoringAlertReopenedEvent build() {
        return new GitHubWebhookSecretScanningPublicMonitoringAlertReopenedEvent(alert, enterprise, installation, organization, repository, sender);
    }
}
