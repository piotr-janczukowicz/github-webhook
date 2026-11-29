package io.github.piotr_janczukowicz.github.webhook.pagebuild;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import java.time.Instant;

final class PageBuildCatalogFixtures {

    private PageBuildCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookPageBuildEvent webhookPageBuildEvent() {
        return GitHubWebhookPageBuildEventBuilder.builder()
                .buildValue(webhookPageBuildValue())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .id(3_000_000_000L)
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookPageBuildValue webhookPageBuildValue() {
        return GitHubWebhookPageBuildValueBuilder.builder()
                .commit("commit")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .duration(1)
                .error(webhookPageBuildValueError())
                .pusher(CommonCatalogFixtures.webhookUser())
                .status("status")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .build();
    }

    static GitHubWebhookPageBuildValueError webhookPageBuildValueError() {
        return GitHubWebhookPageBuildValueErrorBuilder.builder()
                .message("message")
                .build();
    }
}
