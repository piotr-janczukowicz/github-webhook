package io.github.piotr_janczukowicz.github.webhook.organizationcustomproperty;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationCustomPropertySourceType;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationCustomPropertyValueType;
import java.util.List;

@Generated
public final class GitHubWebhookCustomPropertyForOrganizationBuilder {

    private String propertyName;
    private String url;
    private GitHubWebhookOrganizationCustomPropertySourceType sourceType;
    private GitHubWebhookOrganizationCustomPropertyValueType valueType;
    private Boolean required;
    private GitHubWebhookCustomPropertyForOrganizationDefaultValue defaultValue;
    private String description;
    private List<String> allowedValues;
    private GitHubWebhookCustomPropertyForOrganizationValuesEditableBy valuesEditableBy;

    private GitHubWebhookCustomPropertyForOrganizationBuilder() {}

    public static GitHubWebhookCustomPropertyForOrganizationBuilder builder() {
        return new GitHubWebhookCustomPropertyForOrganizationBuilder();
    }

    public static GitHubWebhookCustomPropertyForOrganizationBuilder builder(final GitHubWebhookCustomPropertyForOrganization from) {
        return new GitHubWebhookCustomPropertyForOrganizationBuilder()
                .propertyName(from.propertyName())
                .url(from.url())
                .sourceType(from.sourceType())
                .valueType(from.valueType())
                .required(from.required())
                .defaultValue(from.defaultValue())
                .description(from.description())
                .allowedValues(from.allowedValues())
                .valuesEditableBy(from.valuesEditableBy());
    }

    public GitHubWebhookCustomPropertyForOrganizationBuilder propertyName(final String propertyName) {
        this.propertyName = propertyName;
        return this;
    }

    public GitHubWebhookCustomPropertyForOrganizationBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookCustomPropertyForOrganizationBuilder sourceType(final GitHubWebhookOrganizationCustomPropertySourceType sourceType) {
        this.sourceType = sourceType;
        return this;
    }

    public GitHubWebhookCustomPropertyForOrganizationBuilder valueType(final GitHubWebhookOrganizationCustomPropertyValueType valueType) {
        this.valueType = valueType;
        return this;
    }

    public GitHubWebhookCustomPropertyForOrganizationBuilder required(final Boolean required) {
        this.required = required;
        return this;
    }

    public GitHubWebhookCustomPropertyForOrganizationBuilder defaultValue(final GitHubWebhookCustomPropertyForOrganizationDefaultValue defaultValue) {
        this.defaultValue = defaultValue;
        return this;
    }

    public GitHubWebhookCustomPropertyForOrganizationBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookCustomPropertyForOrganizationBuilder allowedValues(final List<String> allowedValues) {
        this.allowedValues = allowedValues;
        return this;
    }

    public GitHubWebhookCustomPropertyForOrganizationBuilder valuesEditableBy(final GitHubWebhookCustomPropertyForOrganizationValuesEditableBy valuesEditableBy) {
        this.valuesEditableBy = valuesEditableBy;
        return this;
    }

    public GitHubWebhookCustomPropertyForOrganization build() {
        return new GitHubWebhookCustomPropertyForOrganization(propertyName, url, sourceType, valueType, required, defaultValue, description, allowedValues, valuesEditableBy);
    }
}
