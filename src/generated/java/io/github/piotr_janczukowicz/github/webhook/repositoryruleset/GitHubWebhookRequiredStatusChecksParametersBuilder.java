package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubWebhookRequiredStatusChecksParametersBuilder {

    private Boolean doNotEnforceOnCreate;
    private List<GitHubWebhookStatusCheckConfiguration> requiredStatusChecks;
    private boolean strictRequiredStatusChecksPolicy;

    private GitHubWebhookRequiredStatusChecksParametersBuilder() {}

    public static GitHubWebhookRequiredStatusChecksParametersBuilder builder() {
        return new GitHubWebhookRequiredStatusChecksParametersBuilder();
    }

    public static GitHubWebhookRequiredStatusChecksParametersBuilder builder(final GitHubWebhookRequiredStatusChecksParameters from) {
        return new GitHubWebhookRequiredStatusChecksParametersBuilder()
                .doNotEnforceOnCreate(from.doNotEnforceOnCreate())
                .requiredStatusChecks(from.requiredStatusChecks())
                .strictRequiredStatusChecksPolicy(from.strictRequiredStatusChecksPolicy());
    }

    public GitHubWebhookRequiredStatusChecksParametersBuilder doNotEnforceOnCreate(final Boolean doNotEnforceOnCreate) {
        this.doNotEnforceOnCreate = doNotEnforceOnCreate;
        return this;
    }

    public GitHubWebhookRequiredStatusChecksParametersBuilder requiredStatusChecks(final List<GitHubWebhookStatusCheckConfiguration> requiredStatusChecks) {
        this.requiredStatusChecks = requiredStatusChecks;
        return this;
    }

    public GitHubWebhookRequiredStatusChecksParametersBuilder strictRequiredStatusChecksPolicy(final boolean strictRequiredStatusChecksPolicy) {
        this.strictRequiredStatusChecksPolicy = strictRequiredStatusChecksPolicy;
        return this;
    }

    public GitHubWebhookRequiredStatusChecksParameters build() {
        return new GitHubWebhookRequiredStatusChecksParameters(doNotEnforceOnCreate, requiredStatusChecks, strictRequiredStatusChecksPolicy);
    }
}
