package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryIdentifierBuilder {

    private GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryIdentifierType type;
    private String value;

    private GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryIdentifierBuilder() {}

    public static GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryIdentifierBuilder builder() {
        return new GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryIdentifierBuilder();
    }

    public static GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryIdentifierBuilder builder(final GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryIdentifier from) {
        return new GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryIdentifierBuilder()
                .type(from.type())
                .value(from.value());
    }

    public GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryIdentifierBuilder type(final GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryIdentifierType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryIdentifierBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryIdentifier build() {
        return new GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryIdentifier(type, value);
    }
}
