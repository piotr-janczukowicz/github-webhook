package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookSecretScanningPushProtectionExemptionRequestDataItemLocationBuilder {

    private String commit;
    private String branch;
    private String path;

    private GitHubWebhookSecretScanningPushProtectionExemptionRequestDataItemLocationBuilder() {}

    public static GitHubWebhookSecretScanningPushProtectionExemptionRequestDataItemLocationBuilder builder() {
        return new GitHubWebhookSecretScanningPushProtectionExemptionRequestDataItemLocationBuilder();
    }

    public static GitHubWebhookSecretScanningPushProtectionExemptionRequestDataItemLocationBuilder builder(final GitHubWebhookSecretScanningPushProtectionExemptionRequestDataItemLocation from) {
        return new GitHubWebhookSecretScanningPushProtectionExemptionRequestDataItemLocationBuilder()
                .commit(from.commit())
                .branch(from.branch())
                .path(from.path());
    }

    public GitHubWebhookSecretScanningPushProtectionExemptionRequestDataItemLocationBuilder commit(final String commit) {
        this.commit = commit;
        return this;
    }

    public GitHubWebhookSecretScanningPushProtectionExemptionRequestDataItemLocationBuilder branch(final String branch) {
        this.branch = branch;
        return this;
    }

    public GitHubWebhookSecretScanningPushProtectionExemptionRequestDataItemLocationBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubWebhookSecretScanningPushProtectionExemptionRequestDataItemLocation build() {
        return new GitHubWebhookSecretScanningPushProtectionExemptionRequestDataItemLocation(commit, branch, path);
    }
}
