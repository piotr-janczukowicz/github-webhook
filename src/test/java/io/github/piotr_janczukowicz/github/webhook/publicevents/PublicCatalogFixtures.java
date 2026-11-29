package io.github.piotr_janczukowicz.github.webhook.publicevents;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;

final class PublicCatalogFixtures {

    private PublicCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookPublicEvent webhookPublicEvent() {
        return GitHubWebhookPublicEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }
}
