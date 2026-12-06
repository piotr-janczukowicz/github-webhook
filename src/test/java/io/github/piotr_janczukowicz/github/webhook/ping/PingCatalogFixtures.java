package io.github.piotr_janczukowicz.github.webhook.ping;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import java.time.Instant;
import java.util.List;

final class PingCatalogFixtures {

    private PingCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookHookResponse webhookHookResponse() {
        return GitHubWebhookHookResponseBuilder.builder()
                .code(1)
                .status("status")
                .message("message")
                .build();
    }

    static GitHubWebhookPingEvent webhookPingEvent() {
        return GitHubWebhookPingEventBuilder.builder()
                .hook(webhookPingHook())
                .hookId(3_000_000_000L)
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .zen("zen")
                .build();
    }

    static GitHubWebhookPingHook webhookPingHook() {
        return GitHubWebhookPingHookBuilder.builder()
                .active(true)
                .appId(3_000_000_000L)
                .config(webhookPingHookConfig())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .deliveriesUrl("deliveries_url")
                .events(List.of("event"))
                .id(3_000_000_000L)
                .lastResponse(webhookHookResponse())
                .name(GitHubWebhookPingHookName.WEB)
                .pingUrl("ping_url")
                .testUrl("test_url")
                .type("type")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .build();
    }

    static GitHubWebhookPingHookConfig webhookPingHookConfig() {
        return GitHubWebhookPingHookConfigBuilder.builder()
                .contentType(GitHubWebhookPingHookConfigContentType.JSON)
                .insecureSsl(
                        GitHubWebhookPingHookConfigInsecureSsl.of(GitHubWebhookPingHookConfigInsecureSslText.VERIFIED))
                .secret("\"********\"")
                .url("https://example.com/webhook")
                .build();
    }
}
