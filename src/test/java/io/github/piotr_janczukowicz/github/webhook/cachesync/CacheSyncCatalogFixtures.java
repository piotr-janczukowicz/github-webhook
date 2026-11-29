package io.github.piotr_janczukowicz.github.webhook.cachesync;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;

final class CacheSyncCatalogFixtures {

    private CacheSyncCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookCacheSyncEvent webhookCacheSyncEvent() {
        return GitHubWebhookCacheSyncEventBuilder.builder()
                .after("after")
                .before("before")
                .cacheLocation("cache_location")
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .ref("ref")
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }
}
