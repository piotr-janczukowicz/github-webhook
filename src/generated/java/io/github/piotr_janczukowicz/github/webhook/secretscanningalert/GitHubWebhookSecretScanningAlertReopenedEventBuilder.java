package io.github.piotr_janczukowicz.github.webhook.secretscanningalert;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSecretScanningAlertCreatedAlert;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookSecretScanningAlertReopenedEventBuilder {

    private GitHubWebhookSecretScanningAlertCreatedAlert alert;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookSecretScanningAlertReopenedEventBuilder() {}

    public static GitHubWebhookSecretScanningAlertReopenedEventBuilder builder() {
        return new GitHubWebhookSecretScanningAlertReopenedEventBuilder();
    }

    public static GitHubWebhookSecretScanningAlertReopenedEventBuilder builder(final GitHubWebhookSecretScanningAlertReopenedEvent from) {
        return new GitHubWebhookSecretScanningAlertReopenedEventBuilder()
                .alert(from.alert())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookSecretScanningAlertReopenedEventBuilder alert(final GitHubWebhookSecretScanningAlertCreatedAlert alert) {
        this.alert = alert;
        return this;
    }

    public GitHubWebhookSecretScanningAlertReopenedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookSecretScanningAlertReopenedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookSecretScanningAlertReopenedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookSecretScanningAlertReopenedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookSecretScanningAlertReopenedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookSecretScanningAlertReopenedEvent build() {
        return new GitHubWebhookSecretScanningAlertReopenedEvent(alert, enterprise, installation, organization, repository, sender);
    }
}
