package io.github.piotr_janczukowicz.github.webhook.projectcard;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import java.time.Instant;

final class ProjectCardCatalogFixtures {

    private ProjectCardCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookProjectCard webhookProjectCard() {
        return GitHubWebhookProjectCardBuilder.builder()
                .afterId(3_000_000_000L)
                .archived(true)
                .columnId(3_000_000_000L)
                .columnUrl("column_url")
                .contentUrl("content_url")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .creator(CommonCatalogFixtures.webhookUser())
                .id(3_000_000_000L)
                .nodeId("node_id")
                .note("note")
                .projectUrl("project_url")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .build();
    }

    static GitHubWebhookProjectCardConvertedChanges webhookProjectCardConvertedChanges() {
        return GitHubWebhookProjectCardConvertedChangesBuilder.builder()
                .note(CommonCatalogFixtures.webhookIssuesEditedChangesBody())
                .build();
    }

    static GitHubWebhookProjectCardConvertedEvent webhookProjectCardConvertedEvent() {
        return GitHubWebhookProjectCardConvertedEventBuilder.builder()
                .changes(webhookProjectCardConvertedChanges())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .projectCard(webhookProjectCard())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookProjectCardCreatedEvent webhookProjectCardCreatedEvent() {
        return GitHubWebhookProjectCardCreatedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .projectCard(webhookProjectCard())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookProjectCardDeletedEvent webhookProjectCardDeletedEvent() {
        return GitHubWebhookProjectCardDeletedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .projectCard(webhookProjectCardDeletedProjectCard())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookProjectCardDeletedProjectCard webhookProjectCardDeletedProjectCard() {
        return GitHubWebhookProjectCardDeletedProjectCardBuilder.builder()
                .afterId(3_000_000_000L)
                .archived(true)
                .columnId(3_000_000_000L)
                .columnUrl("column_url")
                .contentUrl("content_url")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .creator(CommonCatalogFixtures.webhookIssueAssignee())
                .id(3_000_000_000L)
                .nodeId("node_id")
                .note("note")
                .projectUrl("project_url")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .build();
    }

    static GitHubWebhookProjectCardEditedChanges webhookProjectCardEditedChanges() {
        return GitHubWebhookProjectCardEditedChangesBuilder.builder()
                .note(CommonCatalogFixtures.webhookProjectCardEditedChangesNote())
                .build();
    }

    static GitHubWebhookProjectCardEditedEvent webhookProjectCardEditedEvent() {
        return GitHubWebhookProjectCardEditedEventBuilder.builder()
                .changes(webhookProjectCardEditedChanges())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .projectCard(webhookProjectCard())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookProjectCardMovedChanges webhookProjectCardMovedChanges() {
        return GitHubWebhookProjectCardMovedChangesBuilder.builder()
                .columnId(webhookProjectCardMovedChangesColumnId())
                .build();
    }

    static GitHubWebhookProjectCardMovedChangesColumnId webhookProjectCardMovedChangesColumnId() {
        return GitHubWebhookProjectCardMovedChangesColumnIdBuilder.builder()
                .from(3_000_000_000L)
                .build();
    }

    static GitHubWebhookProjectCardMovedEvent webhookProjectCardMovedEvent() {
        return GitHubWebhookProjectCardMovedEventBuilder.builder()
                .changes(webhookProjectCardMovedChanges())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .projectCard(webhookProjectCardMovedProjectCard())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookProjectCardMovedProjectCard webhookProjectCardMovedProjectCard() {
        return GitHubWebhookProjectCardMovedProjectCardBuilder.builder()
                .afterId(3_000_000_000L)
                .archived(true)
                .columnId(3_000_000_000L)
                .columnUrl("column_url")
                .contentUrl("content_url")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .creator(CommonCatalogFixtures.webhookIssueAssignee())
                .id(3_000_000_000L)
                .nodeId("node_id")
                .note("note")
                .projectUrl("project_url")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .build();
    }
}
