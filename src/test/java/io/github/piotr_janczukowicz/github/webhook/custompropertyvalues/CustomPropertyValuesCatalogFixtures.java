package io.github.piotr_janczukowicz.github.webhook.custompropertyvalues;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import java.util.List;

final class CustomPropertyValuesCatalogFixtures {

    private CustomPropertyValuesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookCustomPropertyValuesUpdatedEvent webhookCustomPropertyValuesUpdatedEvent() {
        return GitHubWebhookCustomPropertyValuesUpdatedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .newPropertyValues(List.of(CommonCatalogFixtures.webhookCustomPropertyValue()))
                .oldPropertyValues(List.of(CommonCatalogFixtures.webhookCustomPropertyValue()))
                .build();
    }
}
