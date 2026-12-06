package io.github.piotr_janczukowicz.github.webhook.secretscanningalert;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSecretScanningAlertCreatedAlert;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookSecretScanningAlertResolvedEventBuilder {

    private GitHubWebhookSecretScanningAlertCreatedAlert alert;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookSecretScanningAlertResolvedEventBuilder() {}

    public static GitHubWebhookSecretScanningAlertResolvedEventBuilder builder() {
        return new GitHubWebhookSecretScanningAlertResolvedEventBuilder();
    }

    public static GitHubWebhookSecretScanningAlertResolvedEventBuilder builder(final GitHubWebhookSecretScanningAlertResolvedEvent from) {
        return new GitHubWebhookSecretScanningAlertResolvedEventBuilder()
                .alert(from.alert())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookSecretScanningAlertResolvedEventBuilder alert(final GitHubWebhookSecretScanningAlertCreatedAlert alert) {
        this.alert = alert;
        return this;
    }

    public GitHubWebhookSecretScanningAlertResolvedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookSecretScanningAlertResolvedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookSecretScanningAlertResolvedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookSecretScanningAlertResolvedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookSecretScanningAlertResolvedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookSecretScanningAlertResolvedEvent build() {
        return new GitHubWebhookSecretScanningAlertResolvedEvent(alert, enterprise, installation, organization, repository, sender);
    }
}
