package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookExemptionRequestMetadataBuilder {

    private String label;
    private GitHubWebhookExemptionRequestMetadataReason reason;
    private String alertTitle;

    private GitHubWebhookExemptionRequestMetadataBuilder() {}

    public static GitHubWebhookExemptionRequestMetadataBuilder builder() {
        return new GitHubWebhookExemptionRequestMetadataBuilder();
    }

    public static GitHubWebhookExemptionRequestMetadataBuilder builder(final GitHubWebhookExemptionRequestMetadata from) {
        return new GitHubWebhookExemptionRequestMetadataBuilder()
                .label(from.label())
                .reason(from.reason())
                .alertTitle(from.alertTitle());
    }

    public GitHubWebhookExemptionRequestMetadataBuilder label(final String label) {
        this.label = label;
        return this;
    }

    public GitHubWebhookExemptionRequestMetadataBuilder reason(final GitHubWebhookExemptionRequestMetadataReason reason) {
        this.reason = reason;
        return this;
    }

    public GitHubWebhookExemptionRequestMetadataBuilder alertTitle(final String alertTitle) {
        this.alertTitle = alertTitle;
        return this;
    }

    public GitHubWebhookExemptionRequestMetadata build() {
        return new GitHubWebhookExemptionRequestMetadata(label, reason, alertTitle);
    }
}
