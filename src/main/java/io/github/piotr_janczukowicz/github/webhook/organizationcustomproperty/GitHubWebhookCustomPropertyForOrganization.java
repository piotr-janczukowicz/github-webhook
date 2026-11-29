package io.github.piotr_janczukowicz.github.webhook.organizationcustomproperty;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.Flavors;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookFlavor;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationCustomPropertySourceType;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationCustomPropertyValueType;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubWebhookFlavor.GHEC, GitHubWebhookFlavor.GHES})
@RecordBuilder
public record GitHubWebhookCustomPropertyForOrganization(
        String propertyName,
        @Nullable String url,
        @Nullable GitHubWebhookOrganizationCustomPropertySourceType sourceType,
        GitHubWebhookOrganizationCustomPropertyValueType valueType,
        @Nullable Boolean required,
        @Nullable GitHubWebhookCustomPropertyForOrganizationDefaultValue defaultValue,
        @Nullable String description,
        @Nullable List<String> allowedValues,
        @Nullable GitHubWebhookCustomPropertyForOrganizationValuesEditableBy valuesEditableBy) {
    public GitHubWebhookCustomPropertyForOrganization {
        requireNonNull(propertyName, "propertyName");
        requireNonNull(valueType, "valueType");
    }
}
