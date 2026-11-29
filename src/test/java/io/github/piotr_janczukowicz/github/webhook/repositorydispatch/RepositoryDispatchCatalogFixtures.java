package io.github.piotr_janczukowicz.github.webhook.repositorydispatch;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import java.util.Map;

final class RepositoryDispatchCatalogFixtures {

    private RepositoryDispatchCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookRepositoryDispatchEvent webhookRepositoryDispatchEvent() {
        return GitHubWebhookRepositoryDispatchEventBuilder.builder()
                .action("action")
                .branch("branch")
                .clientPayload(Map.of("key", "value"))
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }
}
