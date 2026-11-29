package io.github.piotr_janczukowicz.github.webhook.watch;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;

final class WatchCatalogFixtures {

    private WatchCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookWatchStartedEvent webhookWatchStartedEvent() {
        return GitHubWebhookWatchStartedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }
}
