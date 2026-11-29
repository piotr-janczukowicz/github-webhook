package io.github.piotr_janczukowicz.github.webhook.secretscanningscan;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import java.time.Instant;
import java.util.List;

final class SecretScanningScanCatalogFixtures {

    private SecretScanningScanCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookSecretScanningScanCompletedEvent webhookSecretScanningScanCompletedEvent() {
        return GitHubWebhookSecretScanningScanCompletedEventBuilder.builder()
                .type(GitHubWebhookSecretScanningScanCompletedType.BACKFILL)
                .source(GitHubWebhookSecretScanningScanCompletedSource.GIT)
                .startedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .completedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .secretTypes(List.of("secret_type"))
                .customPatternName("custom_pattern_name")
                .customPatternScope(GitHubWebhookSecretScanningScanCompletedCustomPatternScope.REPOSITORY)
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }
}
