package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubWebhookCodeScanningAlertDismissalRequestDataBuilder {

    private GitHubWebhookCodeScanningAlertDismissalRequestDataType type;
    private List<GitHubWebhookDependabotAlertDismissalRequestDataItem> data;

    private GitHubWebhookCodeScanningAlertDismissalRequestDataBuilder() {}

    public static GitHubWebhookCodeScanningAlertDismissalRequestDataBuilder builder() {
        return new GitHubWebhookCodeScanningAlertDismissalRequestDataBuilder();
    }

    public static GitHubWebhookCodeScanningAlertDismissalRequestDataBuilder builder(final GitHubWebhookCodeScanningAlertDismissalRequestData from) {
        return new GitHubWebhookCodeScanningAlertDismissalRequestDataBuilder()
                .type(from.type())
                .data(from.data());
    }

    public GitHubWebhookCodeScanningAlertDismissalRequestDataBuilder type(final GitHubWebhookCodeScanningAlertDismissalRequestDataType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookCodeScanningAlertDismissalRequestDataBuilder data(final List<GitHubWebhookDependabotAlertDismissalRequestDataItem> data) {
        this.data = data;
        return this;
    }

    public GitHubWebhookCodeScanningAlertDismissalRequestData build() {
        return new GitHubWebhookCodeScanningAlertDismissalRequestData(type, data);
    }
}
