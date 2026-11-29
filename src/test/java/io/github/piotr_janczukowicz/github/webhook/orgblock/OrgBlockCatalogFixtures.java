package io.github.piotr_janczukowicz.github.webhook.orgblock;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;

final class OrgBlockCatalogFixtures {

    private OrgBlockCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookOrgBlockBlockedEvent webhookOrgBlockBlockedEvent() {
        return GitHubWebhookOrgBlockBlockedEventBuilder.builder()
                .blockedUser(CommonCatalogFixtures.webhookUser())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookOrgBlockUnblockedEvent webhookOrgBlockUnblockedEvent() {
        return GitHubWebhookOrgBlockUnblockedEventBuilder.builder()
                .blockedUser(CommonCatalogFixtures.webhookUser())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }
}
