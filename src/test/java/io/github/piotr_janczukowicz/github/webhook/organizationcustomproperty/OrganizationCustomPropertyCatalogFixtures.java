package io.github.piotr_janczukowicz.github.webhook.organizationcustomproperty;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationCustomPropertySourceType;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationCustomPropertyValueType;
import java.util.List;

final class OrganizationCustomPropertyCatalogFixtures {

    private OrganizationCustomPropertyCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookCustomPropertyForOrganization webhookCustomPropertyForOrganization() {
        return GitHubWebhookCustomPropertyForOrganizationBuilder.builder()
                .propertyName("property_name")
                .url("url")
                .sourceType(GitHubWebhookOrganizationCustomPropertySourceType.ORGANIZATION)
                .valueType(GitHubWebhookOrganizationCustomPropertyValueType.STRING)
                .required(true)
                .defaultValue(GitHubWebhookCustomPropertyForOrganizationDefaultValue.of("text"))
                .description("description")
                .allowedValues(List.of("allowed_value"))
                .valuesEditableBy(GitHubWebhookCustomPropertyForOrganizationValuesEditableBy.ENTERPRISE_ACTORS)
                .build();
    }

    static GitHubWebhookOrganizationCustomPropertyCreatedEvent webhookOrganizationCustomPropertyCreatedEvent() {
        return GitHubWebhookOrganizationCustomPropertyCreatedEventBuilder.builder()
                .definition(webhookCustomPropertyForOrganization())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookOrganizationCustomPropertyDeletedEvent webhookOrganizationCustomPropertyDeletedEvent() {
        return GitHubWebhookOrganizationCustomPropertyDeletedEventBuilder.builder()
                .definition(CommonCatalogFixtures.webhookCustomPropertyDeletedDefinition())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookOrganizationCustomPropertyUpdatedEvent webhookOrganizationCustomPropertyUpdatedEvent() {
        return GitHubWebhookOrganizationCustomPropertyUpdatedEventBuilder.builder()
                .definition(webhookCustomPropertyForOrganization())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }
}
