package io.github.piotr_janczukowicz.github.webhook.organizationcustompropertyvalues;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import java.util.List;

final class OrganizationCustomPropertyValuesCatalogFixtures {

    private OrganizationCustomPropertyValuesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookOrganizationCustomPropertyValuesUpdatedEvent
            webhookOrganizationCustomPropertyValuesUpdatedEvent() {
        return GitHubWebhookOrganizationCustomPropertyValuesUpdatedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .newPropertyValues(List.of(CommonCatalogFixtures.webhookCustomPropertyValue()))
                .oldPropertyValues(List.of(CommonCatalogFixtures.webhookCustomPropertyValue()))
                .build();
    }
}
