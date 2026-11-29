package io.github.piotr_janczukowicz.github.webhook.customproperty;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationCustomPropertySourceType;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationCustomPropertyValueType;
import java.util.List;

final class CustomPropertyCatalogFixtures {

    private CustomPropertyCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookCustomPropertyCreatedEvent webhookCustomPropertyCreatedEvent() {
        return GitHubWebhookCustomPropertyCreatedEventBuilder.builder()
                .definition(webhookOrganizationCustomProperty())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookCustomPropertyDeletedEvent webhookCustomPropertyDeletedEvent() {
        return GitHubWebhookCustomPropertyDeletedEventBuilder.builder()
                .definition(CommonCatalogFixtures.webhookCustomPropertyDeletedDefinition())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookCustomPropertyPromoteToEnterpriseEvent webhookCustomPropertyPromoteToEnterpriseEvent() {
        return GitHubWebhookCustomPropertyPromoteToEnterpriseEventBuilder.builder()
                .definition(webhookOrganizationCustomProperty())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookCustomPropertyUpdatedEvent webhookCustomPropertyUpdatedEvent() {
        return GitHubWebhookCustomPropertyUpdatedEventBuilder.builder()
                .definition(webhookOrganizationCustomProperty())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookOrganizationCustomProperty webhookOrganizationCustomProperty() {
        return GitHubWebhookOrganizationCustomPropertyBuilder.builder()
                .propertyName("property_name")
                .url("url")
                .sourceType(GitHubWebhookOrganizationCustomPropertySourceType.ORGANIZATION)
                .valueType(GitHubWebhookOrganizationCustomPropertyValueType.STRING)
                .required(true)
                .defaultValue(GitHubWebhookOrganizationCustomPropertyDefaultValue.of("text"))
                .description("description")
                .allowedValues(List.of("allowed_value"))
                .valuesEditableBy(GitHubWebhookOrganizationCustomPropertyValuesEditableBy.ORG_ACTORS)
                .regex("^[a-z0-9-]+$")
                .requireExplicitValues(true)
                .build();
    }
}
