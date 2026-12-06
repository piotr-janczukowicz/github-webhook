package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookStatusCheckConfigurationBuilder {

    private String context;
    private Long integrationId;

    private GitHubWebhookStatusCheckConfigurationBuilder() {}

    public static GitHubWebhookStatusCheckConfigurationBuilder builder() {
        return new GitHubWebhookStatusCheckConfigurationBuilder();
    }

    public static GitHubWebhookStatusCheckConfigurationBuilder builder(final GitHubWebhookStatusCheckConfiguration from) {
        return new GitHubWebhookStatusCheckConfigurationBuilder()
                .context(from.context())
                .integrationId(from.integrationId());
    }

    public GitHubWebhookStatusCheckConfigurationBuilder context(final String context) {
        this.context = context;
        return this;
    }

    public GitHubWebhookStatusCheckConfigurationBuilder integrationId(final Long integrationId) {
        this.integrationId = integrationId;
        return this;
    }

    public GitHubWebhookStatusCheckConfiguration build() {
        return new GitHubWebhookStatusCheckConfiguration(context, integrationId);
    }
}
