package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookDependabotAlertDismissalRequestDataItemBuilder {

    private String alertNumber;

    private GitHubWebhookDependabotAlertDismissalRequestDataItemBuilder() {}

    public static GitHubWebhookDependabotAlertDismissalRequestDataItemBuilder builder() {
        return new GitHubWebhookDependabotAlertDismissalRequestDataItemBuilder();
    }

    public static GitHubWebhookDependabotAlertDismissalRequestDataItemBuilder builder(final GitHubWebhookDependabotAlertDismissalRequestDataItem from) {
        return new GitHubWebhookDependabotAlertDismissalRequestDataItemBuilder()
                .alertNumber(from.alertNumber());
    }

    public GitHubWebhookDependabotAlertDismissalRequestDataItemBuilder alertNumber(final String alertNumber) {
        this.alertNumber = alertNumber;
        return this;
    }

    public GitHubWebhookDependabotAlertDismissalRequestDataItem build() {
        return new GitHubWebhookDependabotAlertDismissalRequestDataItem(alertNumber);
    }
}
