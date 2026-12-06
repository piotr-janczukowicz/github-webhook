package io.github.piotr_janczukowicz.github.webhook.secretscanningalertlocation;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSecretScanningAlertCreatedAlert;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookSecretScanningAlertLocationCreatedEventBuilder {

    private GitHubWebhookSecretScanningAlertCreatedAlert alert;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookSecretScanningAlertLocationCreatedLocation location;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookSecretScanningAlertLocationCreatedEventBuilder() {}

    public static GitHubWebhookSecretScanningAlertLocationCreatedEventBuilder builder() {
        return new GitHubWebhookSecretScanningAlertLocationCreatedEventBuilder();
    }

    public static GitHubWebhookSecretScanningAlertLocationCreatedEventBuilder builder(final GitHubWebhookSecretScanningAlertLocationCreatedEvent from) {
        return new GitHubWebhookSecretScanningAlertLocationCreatedEventBuilder()
                .alert(from.alert())
                .installation(from.installation())
                .location(from.location())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookSecretScanningAlertLocationCreatedEventBuilder alert(final GitHubWebhookSecretScanningAlertCreatedAlert alert) {
        this.alert = alert;
        return this;
    }

    public GitHubWebhookSecretScanningAlertLocationCreatedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookSecretScanningAlertLocationCreatedEventBuilder location(final GitHubWebhookSecretScanningAlertLocationCreatedLocation location) {
        this.location = location;
        return this;
    }

    public GitHubWebhookSecretScanningAlertLocationCreatedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookSecretScanningAlertLocationCreatedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookSecretScanningAlertLocationCreatedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookSecretScanningAlertLocationCreatedEvent build() {
        return new GitHubWebhookSecretScanningAlertLocationCreatedEvent(alert, installation, location, organization, repository, sender);
    }
}
