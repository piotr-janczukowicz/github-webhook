package io.github.piotr_janczukowicz.github.webhook.customproperty;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationCustomPropertySourceType;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationCustomPropertyValueType;
import java.util.List;

@Generated
public final class GitHubWebhookOrganizationCustomPropertyBuilder {

    private String propertyName;
    private String url;
    private GitHubWebhookOrganizationCustomPropertySourceType sourceType;
    private GitHubWebhookOrganizationCustomPropertyValueType valueType;
    private Boolean required;
    private GitHubWebhookOrganizationCustomPropertyDefaultValue defaultValue;
    private String description;
    private List<String> allowedValues;
    private GitHubWebhookOrganizationCustomPropertyValuesEditableBy valuesEditableBy;
    private String regex;
    private Boolean requireExplicitValues;

    private GitHubWebhookOrganizationCustomPropertyBuilder() {}

    public static GitHubWebhookOrganizationCustomPropertyBuilder builder() {
        return new GitHubWebhookOrganizationCustomPropertyBuilder();
    }

    public static GitHubWebhookOrganizationCustomPropertyBuilder builder(final GitHubWebhookOrganizationCustomProperty from) {
        return new GitHubWebhookOrganizationCustomPropertyBuilder()
                .propertyName(from.propertyName())
                .url(from.url())
                .sourceType(from.sourceType())
                .valueType(from.valueType())
                .required(from.required())
                .defaultValue(from.defaultValue())
                .description(from.description())
                .allowedValues(from.allowedValues())
                .valuesEditableBy(from.valuesEditableBy())
                .regex(from.regex())
                .requireExplicitValues(from.requireExplicitValues());
    }

    public GitHubWebhookOrganizationCustomPropertyBuilder propertyName(final String propertyName) {
        this.propertyName = propertyName;
        return this;
    }

    public GitHubWebhookOrganizationCustomPropertyBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookOrganizationCustomPropertyBuilder sourceType(final GitHubWebhookOrganizationCustomPropertySourceType sourceType) {
        this.sourceType = sourceType;
        return this;
    }

    public GitHubWebhookOrganizationCustomPropertyBuilder valueType(final GitHubWebhookOrganizationCustomPropertyValueType valueType) {
        this.valueType = valueType;
        return this;
    }

    public GitHubWebhookOrganizationCustomPropertyBuilder required(final Boolean required) {
        this.required = required;
        return this;
    }

    public GitHubWebhookOrganizationCustomPropertyBuilder defaultValue(final GitHubWebhookOrganizationCustomPropertyDefaultValue defaultValue) {
        this.defaultValue = defaultValue;
        return this;
    }

    public GitHubWebhookOrganizationCustomPropertyBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookOrganizationCustomPropertyBuilder allowedValues(final List<String> allowedValues) {
        this.allowedValues = allowedValues;
        return this;
    }

    public GitHubWebhookOrganizationCustomPropertyBuilder valuesEditableBy(final GitHubWebhookOrganizationCustomPropertyValuesEditableBy valuesEditableBy) {
        this.valuesEditableBy = valuesEditableBy;
        return this;
    }

    public GitHubWebhookOrganizationCustomPropertyBuilder regex(final String regex) {
        this.regex = regex;
        return this;
    }

    public GitHubWebhookOrganizationCustomPropertyBuilder requireExplicitValues(final Boolean requireExplicitValues) {
        this.requireExplicitValues = requireExplicitValues;
        return this;
    }

    public GitHubWebhookOrganizationCustomProperty build() {
        return new GitHubWebhookOrganizationCustomProperty(propertyName, url, sourceType, valueType, required, defaultValue, description, allowedValues, valuesEditableBy, regex, requireExplicitValues);
    }
}
