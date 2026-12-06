package io.github.piotr_janczukowicz.github.webhook.deploykey;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import java.time.Instant;

final class DeployKeyCatalogFixtures {

    private DeployKeyCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookDeployKeyCreatedEvent webhookDeployKeyCreatedEvent() {
        return GitHubWebhookDeployKeyCreatedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .key(webhookDeployKeyCreatedKey())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookDeployKeyCreatedKey webhookDeployKeyCreatedKey() {
        return GitHubWebhookDeployKeyCreatedKeyBuilder.builder()
                .addedBy("added_by")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .id(3_000_000_000L)
                .key("key")
                .lastUsed(Instant.parse("2026-01-01T00:00:00Z"))
                .readOnly(true)
                .title("title")
                .url("url")
                .verified(true)
                .enabled(true)
                .build();
    }

    static GitHubWebhookDeployKeyDeletedEvent webhookDeployKeyDeletedEvent() {
        return GitHubWebhookDeployKeyDeletedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .key(webhookDeployKeyCreatedKey())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }
}
