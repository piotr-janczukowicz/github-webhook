package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookCustomPropertyValueBuilder {

    private String propertyName;
    private GitHubWebhookCustomPropertyValueValue value;

    private GitHubWebhookCustomPropertyValueBuilder() {}

    public static GitHubWebhookCustomPropertyValueBuilder builder() {
        return new GitHubWebhookCustomPropertyValueBuilder();
    }

    public static GitHubWebhookCustomPropertyValueBuilder builder(final GitHubWebhookCustomPropertyValue from) {
        return new GitHubWebhookCustomPropertyValueBuilder()
                .propertyName(from.propertyName())
                .value(from.value());
    }

    public GitHubWebhookCustomPropertyValueBuilder propertyName(final String propertyName) {
        this.propertyName = propertyName;
        return this;
    }

    public GitHubWebhookCustomPropertyValueBuilder value(final GitHubWebhookCustomPropertyValueValue value) {
        this.value = value;
        return this;
    }

    public GitHubWebhookCustomPropertyValue build() {
        return new GitHubWebhookCustomPropertyValue(propertyName, value);
    }
}
