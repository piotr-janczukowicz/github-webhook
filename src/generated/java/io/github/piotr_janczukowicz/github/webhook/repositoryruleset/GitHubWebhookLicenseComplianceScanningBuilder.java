package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookLicenseComplianceScanningBuilder {

    private GitHubWebhookLicenseComplianceScanningType type;

    private GitHubWebhookLicenseComplianceScanningBuilder() {}

    public static GitHubWebhookLicenseComplianceScanningBuilder builder() {
        return new GitHubWebhookLicenseComplianceScanningBuilder();
    }

    public static GitHubWebhookLicenseComplianceScanningBuilder builder(final GitHubWebhookLicenseComplianceScanning from) {
        return new GitHubWebhookLicenseComplianceScanningBuilder()
                .type(from.type());
    }

    public GitHubWebhookLicenseComplianceScanningBuilder type(final GitHubWebhookLicenseComplianceScanningType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookLicenseComplianceScanning build() {
        return new GitHubWebhookLicenseComplianceScanning(type);
    }
}
