package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookSecretScanningAlertDismissalRequestDataItemBuilder {

    private GitHubWebhookSecretScanningAlertDismissalRequestDataItemReason reason;
    private String secretType;
    private String alertNumber;

    private GitHubWebhookSecretScanningAlertDismissalRequestDataItemBuilder() {}

    public static GitHubWebhookSecretScanningAlertDismissalRequestDataItemBuilder builder() {
        return new GitHubWebhookSecretScanningAlertDismissalRequestDataItemBuilder();
    }

    public static GitHubWebhookSecretScanningAlertDismissalRequestDataItemBuilder builder(final GitHubWebhookSecretScanningAlertDismissalRequestDataItem from) {
        return new GitHubWebhookSecretScanningAlertDismissalRequestDataItemBuilder()
                .reason(from.reason())
                .secretType(from.secretType())
                .alertNumber(from.alertNumber());
    }

    public GitHubWebhookSecretScanningAlertDismissalRequestDataItemBuilder reason(final GitHubWebhookSecretScanningAlertDismissalRequestDataItemReason reason) {
        this.reason = reason;
        return this;
    }

    public GitHubWebhookSecretScanningAlertDismissalRequestDataItemBuilder secretType(final String secretType) {
        this.secretType = secretType;
        return this;
    }

    public GitHubWebhookSecretScanningAlertDismissalRequestDataItemBuilder alertNumber(final String alertNumber) {
        this.alertNumber = alertNumber;
        return this;
    }

    public GitHubWebhookSecretScanningAlertDismissalRequestDataItem build() {
        return new GitHubWebhookSecretScanningAlertDismissalRequestDataItem(reason, secretType, alertNumber);
    }
}
