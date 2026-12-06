package io.github.piotr_janczukowicz.github.webhook.secretscanningalertlocation;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookSecretScanningAlertLocationCreatedLocationBuilder {

    private GitHubWebhookSecretScanningAlertLocationCreatedLocationType type;
    private GitHubWebhookSecretScanningAlertLocationCreatedLocationDetails details;

    private GitHubWebhookSecretScanningAlertLocationCreatedLocationBuilder() {}

    public static GitHubWebhookSecretScanningAlertLocationCreatedLocationBuilder builder() {
        return new GitHubWebhookSecretScanningAlertLocationCreatedLocationBuilder();
    }

    public static GitHubWebhookSecretScanningAlertLocationCreatedLocationBuilder builder(final GitHubWebhookSecretScanningAlertLocationCreatedLocation from) {
        return new GitHubWebhookSecretScanningAlertLocationCreatedLocationBuilder()
                .type(from.type())
                .details(from.details());
    }

    public GitHubWebhookSecretScanningAlertLocationCreatedLocationBuilder type(final GitHubWebhookSecretScanningAlertLocationCreatedLocationType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookSecretScanningAlertLocationCreatedLocationBuilder details(final GitHubWebhookSecretScanningAlertLocationCreatedLocationDetails details) {
        this.details = details;
        return this;
    }

    public GitHubWebhookSecretScanningAlertLocationCreatedLocation build() {
        return new GitHubWebhookSecretScanningAlertLocationCreatedLocation(type, details);
    }
}
