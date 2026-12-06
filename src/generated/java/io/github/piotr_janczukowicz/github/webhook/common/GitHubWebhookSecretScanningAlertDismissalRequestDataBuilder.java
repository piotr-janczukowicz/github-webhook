package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubWebhookSecretScanningAlertDismissalRequestDataBuilder {

    private GitHubWebhookSecretScanningAlertDismissalRequestDataType type;
    private List<GitHubWebhookSecretScanningAlertDismissalRequestDataItem> data;

    private GitHubWebhookSecretScanningAlertDismissalRequestDataBuilder() {}

    public static GitHubWebhookSecretScanningAlertDismissalRequestDataBuilder builder() {
        return new GitHubWebhookSecretScanningAlertDismissalRequestDataBuilder();
    }

    public static GitHubWebhookSecretScanningAlertDismissalRequestDataBuilder builder(final GitHubWebhookSecretScanningAlertDismissalRequestData from) {
        return new GitHubWebhookSecretScanningAlertDismissalRequestDataBuilder()
                .type(from.type())
                .data(from.data());
    }

    public GitHubWebhookSecretScanningAlertDismissalRequestDataBuilder type(final GitHubWebhookSecretScanningAlertDismissalRequestDataType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookSecretScanningAlertDismissalRequestDataBuilder data(final List<GitHubWebhookSecretScanningAlertDismissalRequestDataItem> data) {
        this.data = data;
        return this;
    }

    public GitHubWebhookSecretScanningAlertDismissalRequestData build() {
        return new GitHubWebhookSecretScanningAlertDismissalRequestData(type, data);
    }
}
