package io.github.piotr_janczukowicz.github.webhook.secretscanningcustompattern;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import java.time.Instant;
import java.util.List;

final class SecretScanningCustomPatternCatalogFixtures {

    private SecretScanningCustomPatternCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookSecretScanningCustomPatternBulkDryRunCompletedEvent
            webhookSecretScanningCustomPatternBulkDryRunCompletedEvent() {
        return GitHubWebhookSecretScanningCustomPatternBulkDryRunCompletedEventBuilder.builder()
                .dryRun(webhookSecretScanningCustomPatternBulkDryRunStatus())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookSecretScanningCustomPatternBulkDryRunStatus
            webhookSecretScanningCustomPatternBulkDryRunStatus() {
        return GitHubWebhookSecretScanningCustomPatternBulkDryRunStatusBuilder.builder()
                .dryRunId(3_000_000_000L)
                .status(GitHubWebhookSecretScanningCustomPatternBulkDryRunStatusStatus.PENDING)
                .totalRepos(1)
                .startedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .finishedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .patterns(List.of(webhookSecretScanningCustomPatternDryRunResult()))
                .build();
    }

    static GitHubWebhookSecretScanningCustomPatternDryRunResult webhookSecretScanningCustomPatternDryRunResult() {
        return GitHubWebhookSecretScanningCustomPatternDryRunResultBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .customPatternVersion("custom_pattern_version")
                .status(GitHubWebhookSecretScanningCustomPatternDryRunResultStatus.PENDING)
                .matchCount(1)
                .reason("reason")
                .build();
    }
}
