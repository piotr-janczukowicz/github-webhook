package io.github.piotr_janczukowicz.github.webhook.customproperty;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationCustomPropertySourceType;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationCustomPropertyValueType;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookOrganizationCustomProperty(
        String propertyName,
        @Nullable String url,
        @Nullable GitHubWebhookOrganizationCustomPropertySourceType sourceType,
        GitHubWebhookOrganizationCustomPropertyValueType valueType,
        @Nullable Boolean required,
        @Nullable GitHubWebhookOrganizationCustomPropertyDefaultValue defaultValue,
        @Nullable String description,
        @Nullable List<String> allowedValues,
        @Nullable GitHubWebhookOrganizationCustomPropertyValuesEditableBy valuesEditableBy,
        @Nullable String regex,
        @Nullable Boolean requireExplicitValues) {
    public GitHubWebhookOrganizationCustomProperty {
        requireNonNull(propertyName, "propertyName");
        requireNonNull(valueType, "valueType");
    }
}
