package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookCustomPropertyDeletedDefinitionBuilder {

    private String propertyName;

    private GitHubWebhookCustomPropertyDeletedDefinitionBuilder() {}

    public static GitHubWebhookCustomPropertyDeletedDefinitionBuilder builder() {
        return new GitHubWebhookCustomPropertyDeletedDefinitionBuilder();
    }

    public static GitHubWebhookCustomPropertyDeletedDefinitionBuilder builder(final GitHubWebhookCustomPropertyDeletedDefinition from) {
        return new GitHubWebhookCustomPropertyDeletedDefinitionBuilder()
                .propertyName(from.propertyName());
    }

    public GitHubWebhookCustomPropertyDeletedDefinitionBuilder propertyName(final String propertyName) {
        this.propertyName = propertyName;
        return this;
    }

    public GitHubWebhookCustomPropertyDeletedDefinition build() {
        return new GitHubWebhookCustomPropertyDeletedDefinition(propertyName);
    }
}
