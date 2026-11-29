package io.github.piotr_janczukowicz.github.webhook.enterprise;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;

final class EnterpriseCatalogFixtures {

    private EnterpriseCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookEnterpriseAnonymousAccessDisabledEvent webhookEnterpriseAnonymousAccessDisabledEvent() {
        return GitHubWebhookEnterpriseAnonymousAccessDisabledEventBuilder.builder()
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookEnterpriseAnonymousAccessEnabledEvent webhookEnterpriseAnonymousAccessEnabledEvent() {
        return GitHubWebhookEnterpriseAnonymousAccessEnabledEventBuilder.builder()
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }
}
