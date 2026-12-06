package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubWebhookDependabotAlertDismissalRequestDataBuilder {

    private GitHubWebhookDependabotAlertDismissalRequestDataType type;
    private List<GitHubWebhookDependabotAlertDismissalRequestDataItem> data;

    private GitHubWebhookDependabotAlertDismissalRequestDataBuilder() {}

    public static GitHubWebhookDependabotAlertDismissalRequestDataBuilder builder() {
        return new GitHubWebhookDependabotAlertDismissalRequestDataBuilder();
    }

    public static GitHubWebhookDependabotAlertDismissalRequestDataBuilder builder(final GitHubWebhookDependabotAlertDismissalRequestData from) {
        return new GitHubWebhookDependabotAlertDismissalRequestDataBuilder()
                .type(from.type())
                .data(from.data());
    }

    public GitHubWebhookDependabotAlertDismissalRequestDataBuilder type(final GitHubWebhookDependabotAlertDismissalRequestDataType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookDependabotAlertDismissalRequestDataBuilder data(final List<GitHubWebhookDependabotAlertDismissalRequestDataItem> data) {
        this.data = data;
        return this;
    }

    public GitHubWebhookDependabotAlertDismissalRequestData build() {
        return new GitHubWebhookDependabotAlertDismissalRequestData(type, data);
    }
}
