package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookSecretScanningAlertCreatedAlertMetadataBuilder {

    private String key;
    private String value;

    private GitHubWebhookSecretScanningAlertCreatedAlertMetadataBuilder() {}

    public static GitHubWebhookSecretScanningAlertCreatedAlertMetadataBuilder builder() {
        return new GitHubWebhookSecretScanningAlertCreatedAlertMetadataBuilder();
    }

    public static GitHubWebhookSecretScanningAlertCreatedAlertMetadataBuilder builder(final GitHubWebhookSecretScanningAlertCreatedAlertMetadata from) {
        return new GitHubWebhookSecretScanningAlertCreatedAlertMetadataBuilder()
                .key(from.key())
                .value(from.value());
    }

    public GitHubWebhookSecretScanningAlertCreatedAlertMetadataBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitHubWebhookSecretScanningAlertCreatedAlertMetadataBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitHubWebhookSecretScanningAlertCreatedAlertMetadata build() {
        return new GitHubWebhookSecretScanningAlertCreatedAlertMetadata(key, value);
    }
}
