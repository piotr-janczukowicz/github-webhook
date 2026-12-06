package io.github.piotr_janczukowicz.github.webhook.securityadvisory;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryIdentifierBuilder {

    private String type;
    private String value;

    private GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryIdentifierBuilder() {}

    public static GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryIdentifierBuilder builder() {
        return new GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryIdentifierBuilder();
    }

    public static GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryIdentifierBuilder builder(final GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryIdentifier from) {
        return new GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryIdentifierBuilder()
                .type(from.type())
                .value(from.value());
    }

    public GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryIdentifierBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryIdentifierBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryIdentifier build() {
        return new GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryIdentifier(type, value);
    }
}
