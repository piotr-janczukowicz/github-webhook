package io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;

@Generated
public final class GitHubWebhookSecretScanningPublicMonitoringAlertValidatedEventBuilder {

    private GitHubWebhookPublicMonitoringAlertWebhook alert;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;

    private GitHubWebhookSecretScanningPublicMonitoringAlertValidatedEventBuilder() {}

    public static GitHubWebhookSecretScanningPublicMonitoringAlertValidatedEventBuilder builder() {
        return new GitHubWebhookSecretScanningPublicMonitoringAlertValidatedEventBuilder();
    }

    public static GitHubWebhookSecretScanningPublicMonitoringAlertValidatedEventBuilder builder(final GitHubWebhookSecretScanningPublicMonitoringAlertValidatedEvent from) {
        return new GitHubWebhookSecretScanningPublicMonitoringAlertValidatedEventBuilder()
                .alert(from.alert())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository());
    }

    public GitHubWebhookSecretScanningPublicMonitoringAlertValidatedEventBuilder alert(final GitHubWebhookPublicMonitoringAlertWebhook alert) {
        this.alert = alert;
        return this;
    }

    public GitHubWebhookSecretScanningPublicMonitoringAlertValidatedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookSecretScanningPublicMonitoringAlertValidatedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookSecretScanningPublicMonitoringAlertValidatedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookSecretScanningPublicMonitoringAlertValidatedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookSecretScanningPublicMonitoringAlertValidatedEvent build() {
        return new GitHubWebhookSecretScanningPublicMonitoringAlertValidatedEvent(alert, enterprise, installation, organization, repository);
    }
}
