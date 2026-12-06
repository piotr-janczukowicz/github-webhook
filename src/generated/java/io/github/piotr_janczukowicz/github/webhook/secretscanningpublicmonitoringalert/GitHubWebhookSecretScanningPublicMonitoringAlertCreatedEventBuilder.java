package io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;

@Generated
public final class GitHubWebhookSecretScanningPublicMonitoringAlertCreatedEventBuilder {

    private GitHubWebhookPublicMonitoringAlertWebhook alert;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;

    private GitHubWebhookSecretScanningPublicMonitoringAlertCreatedEventBuilder() {}

    public static GitHubWebhookSecretScanningPublicMonitoringAlertCreatedEventBuilder builder() {
        return new GitHubWebhookSecretScanningPublicMonitoringAlertCreatedEventBuilder();
    }

    public static GitHubWebhookSecretScanningPublicMonitoringAlertCreatedEventBuilder builder(final GitHubWebhookSecretScanningPublicMonitoringAlertCreatedEvent from) {
        return new GitHubWebhookSecretScanningPublicMonitoringAlertCreatedEventBuilder()
                .alert(from.alert())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository());
    }

    public GitHubWebhookSecretScanningPublicMonitoringAlertCreatedEventBuilder alert(final GitHubWebhookPublicMonitoringAlertWebhook alert) {
        this.alert = alert;
        return this;
    }

    public GitHubWebhookSecretScanningPublicMonitoringAlertCreatedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookSecretScanningPublicMonitoringAlertCreatedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookSecretScanningPublicMonitoringAlertCreatedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookSecretScanningPublicMonitoringAlertCreatedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookSecretScanningPublicMonitoringAlertCreatedEvent build() {
        return new GitHubWebhookSecretScanningPublicMonitoringAlertCreatedEvent(alert, enterprise, installation, organization, repository);
    }
}
