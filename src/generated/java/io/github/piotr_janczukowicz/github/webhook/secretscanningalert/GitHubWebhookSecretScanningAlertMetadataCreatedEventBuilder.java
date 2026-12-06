package io.github.piotr_janczukowicz.github.webhook.secretscanningalert;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSecretScanningAlertCreatedAlert;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookSecretScanningAlertMetadataCreatedEventBuilder {

    private GitHubWebhookSecretScanningAlertCreatedAlert alert;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookSecretScanningAlertMetadataCreatedEventBuilder() {}

    public static GitHubWebhookSecretScanningAlertMetadataCreatedEventBuilder builder() {
        return new GitHubWebhookSecretScanningAlertMetadataCreatedEventBuilder();
    }

    public static GitHubWebhookSecretScanningAlertMetadataCreatedEventBuilder builder(final GitHubWebhookSecretScanningAlertMetadataCreatedEvent from) {
        return new GitHubWebhookSecretScanningAlertMetadataCreatedEventBuilder()
                .alert(from.alert())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookSecretScanningAlertMetadataCreatedEventBuilder alert(final GitHubWebhookSecretScanningAlertCreatedAlert alert) {
        this.alert = alert;
        return this;
    }

    public GitHubWebhookSecretScanningAlertMetadataCreatedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookSecretScanningAlertMetadataCreatedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookSecretScanningAlertMetadataCreatedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookSecretScanningAlertMetadataCreatedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookSecretScanningAlertMetadataCreatedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookSecretScanningAlertMetadataCreatedEvent build() {
        return new GitHubWebhookSecretScanningAlertMetadataCreatedEvent(alert, enterprise, installation, organization, repository, sender);
    }
}
