package io.github.piotr_janczukowicz.github.webhook.meta;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import java.time.Instant;
import java.util.List;

final class MetaCatalogFixtures {

    private MetaCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookMetaDeletedEvent webhookMetaDeletedEvent() {
        return GitHubWebhookMetaDeletedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .hook(webhookMetaDeletedHook())
                .hookId(3_000_000_000L)
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookMetaDeletedHook webhookMetaDeletedHook() {
        return GitHubWebhookMetaDeletedHookBuilder.builder()
                .active(true)
                .config(webhookMetaDeletedHookConfig())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .events(List.of(GitHubWebhookMetaDeletedHookEvent.EMPTY))
                .id(3_000_000_000L)
                .name("name")
                .type("type")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    static GitHubWebhookMetaDeletedHookConfig webhookMetaDeletedHookConfig() {
        return GitHubWebhookMetaDeletedHookConfigBuilder.builder()
                .contentType(GitHubWebhookMetaDeletedHookConfigContentType.JSON)
                .insecureSsl("insecure_ssl")
                .secret("secret")
                .url("url")
                .build();
    }
}
