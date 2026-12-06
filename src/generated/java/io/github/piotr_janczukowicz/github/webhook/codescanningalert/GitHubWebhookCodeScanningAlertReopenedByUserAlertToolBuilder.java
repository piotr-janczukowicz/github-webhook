package io.github.piotr_janczukowicz.github.webhook.codescanningalert;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookCodeScanningAlertReopenedByUserAlertToolBuilder {

    private String name;
    private String version;

    private GitHubWebhookCodeScanningAlertReopenedByUserAlertToolBuilder() {}

    public static GitHubWebhookCodeScanningAlertReopenedByUserAlertToolBuilder builder() {
        return new GitHubWebhookCodeScanningAlertReopenedByUserAlertToolBuilder();
    }

    public static GitHubWebhookCodeScanningAlertReopenedByUserAlertToolBuilder builder(final GitHubWebhookCodeScanningAlertReopenedByUserAlertTool from) {
        return new GitHubWebhookCodeScanningAlertReopenedByUserAlertToolBuilder()
                .name(from.name())
                .version(from.version());
    }

    public GitHubWebhookCodeScanningAlertReopenedByUserAlertToolBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookCodeScanningAlertReopenedByUserAlertToolBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitHubWebhookCodeScanningAlertReopenedByUserAlertTool build() {
        return new GitHubWebhookCodeScanningAlertReopenedByUserAlertTool(name, version);
    }
}
