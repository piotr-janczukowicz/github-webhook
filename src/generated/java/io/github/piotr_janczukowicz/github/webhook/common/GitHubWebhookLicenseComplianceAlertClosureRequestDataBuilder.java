package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubWebhookLicenseComplianceAlertClosureRequestDataBuilder {

    private GitHubWebhookLicenseComplianceAlertClosureRequestDataType type;
    private List<GitHubWebhookDependabotAlertDismissalRequestDataItem> data;

    private GitHubWebhookLicenseComplianceAlertClosureRequestDataBuilder() {}

    public static GitHubWebhookLicenseComplianceAlertClosureRequestDataBuilder builder() {
        return new GitHubWebhookLicenseComplianceAlertClosureRequestDataBuilder();
    }

    public static GitHubWebhookLicenseComplianceAlertClosureRequestDataBuilder builder(final GitHubWebhookLicenseComplianceAlertClosureRequestData from) {
        return new GitHubWebhookLicenseComplianceAlertClosureRequestDataBuilder()
                .type(from.type())
                .data(from.data());
    }

    public GitHubWebhookLicenseComplianceAlertClosureRequestDataBuilder type(final GitHubWebhookLicenseComplianceAlertClosureRequestDataType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookLicenseComplianceAlertClosureRequestDataBuilder data(final List<GitHubWebhookDependabotAlertDismissalRequestDataItem> data) {
        this.data = data;
        return this;
    }

    public GitHubWebhookLicenseComplianceAlertClosureRequestData build() {
        return new GitHubWebhookLicenseComplianceAlertClosureRequestData(type, data);
    }
}
