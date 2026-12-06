package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookCodeScanningBuilder {

    private GitHubWebhookCodeScanningType type;
    private GitHubWebhookCodeScanningParameters parameters;

    private GitHubWebhookCodeScanningBuilder() {}

    public static GitHubWebhookCodeScanningBuilder builder() {
        return new GitHubWebhookCodeScanningBuilder();
    }

    public static GitHubWebhookCodeScanningBuilder builder(final GitHubWebhookCodeScanning from) {
        return new GitHubWebhookCodeScanningBuilder()
                .type(from.type())
                .parameters(from.parameters());
    }

    public GitHubWebhookCodeScanningBuilder type(final GitHubWebhookCodeScanningType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookCodeScanningBuilder parameters(final GitHubWebhookCodeScanningParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubWebhookCodeScanning build() {
        return new GitHubWebhookCodeScanning(type, parameters);
    }
}
