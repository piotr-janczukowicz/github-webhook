package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubWebhookSecretScanningPushProtectionExemptionRequestDataItemBuilder {

    private String secretType;
    private List<GitHubWebhookSecretScanningPushProtectionExemptionRequestDataItemLocation> locations;

    private GitHubWebhookSecretScanningPushProtectionExemptionRequestDataItemBuilder() {}

    public static GitHubWebhookSecretScanningPushProtectionExemptionRequestDataItemBuilder builder() {
        return new GitHubWebhookSecretScanningPushProtectionExemptionRequestDataItemBuilder();
    }

    public static GitHubWebhookSecretScanningPushProtectionExemptionRequestDataItemBuilder builder(final GitHubWebhookSecretScanningPushProtectionExemptionRequestDataItem from) {
        return new GitHubWebhookSecretScanningPushProtectionExemptionRequestDataItemBuilder()
                .secretType(from.secretType())
                .locations(from.locations());
    }

    public GitHubWebhookSecretScanningPushProtectionExemptionRequestDataItemBuilder secretType(final String secretType) {
        this.secretType = secretType;
        return this;
    }

    public GitHubWebhookSecretScanningPushProtectionExemptionRequestDataItemBuilder locations(final List<GitHubWebhookSecretScanningPushProtectionExemptionRequestDataItemLocation> locations) {
        this.locations = locations;
        return this;
    }

    public GitHubWebhookSecretScanningPushProtectionExemptionRequestDataItem build() {
        return new GitHubWebhookSecretScanningPushProtectionExemptionRequestDataItem(secretType, locations);
    }
}
