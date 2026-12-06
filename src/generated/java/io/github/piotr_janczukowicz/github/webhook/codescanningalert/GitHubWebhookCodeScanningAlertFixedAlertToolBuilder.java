package io.github.piotr_janczukowicz.github.webhook.codescanningalert;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookCodeScanningAlertFixedAlertToolBuilder {

    private String guid;
    private String name;
    private String version;

    private GitHubWebhookCodeScanningAlertFixedAlertToolBuilder() {}

    public static GitHubWebhookCodeScanningAlertFixedAlertToolBuilder builder() {
        return new GitHubWebhookCodeScanningAlertFixedAlertToolBuilder();
    }

    public static GitHubWebhookCodeScanningAlertFixedAlertToolBuilder builder(final GitHubWebhookCodeScanningAlertFixedAlertTool from) {
        return new GitHubWebhookCodeScanningAlertFixedAlertToolBuilder()
                .guid(from.guid())
                .name(from.name())
                .version(from.version());
    }

    public GitHubWebhookCodeScanningAlertFixedAlertToolBuilder guid(final String guid) {
        this.guid = guid;
        return this;
    }

    public GitHubWebhookCodeScanningAlertFixedAlertToolBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookCodeScanningAlertFixedAlertToolBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitHubWebhookCodeScanningAlertFixedAlertTool build() {
        return new GitHubWebhookCodeScanningAlertFixedAlertTool(guid, name, version);
    }
}
