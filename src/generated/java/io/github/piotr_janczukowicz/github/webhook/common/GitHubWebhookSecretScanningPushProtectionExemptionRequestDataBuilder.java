package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubWebhookSecretScanningPushProtectionExemptionRequestDataBuilder {

    private GitHubWebhookSecretScanningPushProtectionExemptionRequestDataType type;
    private List<GitHubWebhookSecretScanningPushProtectionExemptionRequestDataItem> data;

    private GitHubWebhookSecretScanningPushProtectionExemptionRequestDataBuilder() {}

    public static GitHubWebhookSecretScanningPushProtectionExemptionRequestDataBuilder builder() {
        return new GitHubWebhookSecretScanningPushProtectionExemptionRequestDataBuilder();
    }

    public static GitHubWebhookSecretScanningPushProtectionExemptionRequestDataBuilder builder(final GitHubWebhookSecretScanningPushProtectionExemptionRequestData from) {
        return new GitHubWebhookSecretScanningPushProtectionExemptionRequestDataBuilder()
                .type(from.type())
                .data(from.data());
    }

    public GitHubWebhookSecretScanningPushProtectionExemptionRequestDataBuilder type(final GitHubWebhookSecretScanningPushProtectionExemptionRequestDataType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookSecretScanningPushProtectionExemptionRequestDataBuilder data(final List<GitHubWebhookSecretScanningPushProtectionExemptionRequestDataItem> data) {
        this.data = data;
        return this;
    }

    public GitHubWebhookSecretScanningPushProtectionExemptionRequestData build() {
        return new GitHubWebhookSecretScanningPushProtectionExemptionRequestData(type, data);
    }
}
