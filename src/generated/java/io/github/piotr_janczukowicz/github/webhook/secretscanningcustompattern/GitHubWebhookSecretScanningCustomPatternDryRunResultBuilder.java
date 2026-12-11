package io.github.piotr_janczukowicz.github.webhook.secretscanningcustompattern;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookSecretScanningCustomPatternDryRunResultBuilder {

    private long id;
    private String name;
    private String customPatternVersion;
    private GitHubWebhookSecretScanningCustomPatternDryRunResultStatus status;
    private int matchCount;
    private String reason;

    private GitHubWebhookSecretScanningCustomPatternDryRunResultBuilder() {}

    public static GitHubWebhookSecretScanningCustomPatternDryRunResultBuilder builder() {
        return new GitHubWebhookSecretScanningCustomPatternDryRunResultBuilder();
    }

    public static GitHubWebhookSecretScanningCustomPatternDryRunResultBuilder builder(final GitHubWebhookSecretScanningCustomPatternDryRunResult from) {
        return new GitHubWebhookSecretScanningCustomPatternDryRunResultBuilder()
                .id(from.id())
                .name(from.name())
                .customPatternVersion(from.customPatternVersion())
                .status(from.status())
                .matchCount(from.matchCount())
                .reason(from.reason());
    }

    public GitHubWebhookSecretScanningCustomPatternDryRunResultBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookSecretScanningCustomPatternDryRunResultBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookSecretScanningCustomPatternDryRunResultBuilder customPatternVersion(final String customPatternVersion) {
        this.customPatternVersion = customPatternVersion;
        return this;
    }

    public GitHubWebhookSecretScanningCustomPatternDryRunResultBuilder status(final GitHubWebhookSecretScanningCustomPatternDryRunResultStatus status) {
        this.status = status;
        return this;
    }

    public GitHubWebhookSecretScanningCustomPatternDryRunResultBuilder matchCount(final int matchCount) {
        this.matchCount = matchCount;
        return this;
    }

    public GitHubWebhookSecretScanningCustomPatternDryRunResultBuilder reason(final String reason) {
        this.reason = reason;
        return this;
    }

    public GitHubWebhookSecretScanningCustomPatternDryRunResult build() {
        return new GitHubWebhookSecretScanningCustomPatternDryRunResult(id, name, customPatternVersion, status, matchCount, reason);
    }
}
