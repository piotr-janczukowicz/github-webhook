package io.github.piotr_janczukowicz.github.webhook.projectcolumn;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import java.time.Instant;

final class ProjectColumnCatalogFixtures {

    private ProjectColumnCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookProjectColumn webhookProjectColumn() {
        return GitHubWebhookProjectColumnBuilder.builder()
                .afterId(3_000_000_000L)
                .cardsUrl("cards_url")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .id(3_000_000_000L)
                .name("name")
                .nodeId("node_id")
                .projectUrl("project_url")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .build();
    }

    static GitHubWebhookProjectColumnCreatedEvent webhookProjectColumnCreatedEvent() {
        return GitHubWebhookProjectColumnCreatedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .projectColumn(webhookProjectColumn())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookProjectColumnDeletedEvent webhookProjectColumnDeletedEvent() {
        return GitHubWebhookProjectColumnDeletedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .projectColumn(webhookProjectColumn())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookProjectColumnEditedChanges webhookProjectColumnEditedChanges() {
        return GitHubWebhookProjectColumnEditedChangesBuilder.builder()
                .name(CommonCatalogFixtures.webhookIssuesEditedChangesBody())
                .build();
    }

    static GitHubWebhookProjectColumnEditedEvent webhookProjectColumnEditedEvent() {
        return GitHubWebhookProjectColumnEditedEventBuilder.builder()
                .changes(webhookProjectColumnEditedChanges())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .projectColumn(webhookProjectColumn())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookProjectColumnMovedEvent webhookProjectColumnMovedEvent() {
        return GitHubWebhookProjectColumnMovedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .projectColumn(webhookProjectColumn())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }
}
