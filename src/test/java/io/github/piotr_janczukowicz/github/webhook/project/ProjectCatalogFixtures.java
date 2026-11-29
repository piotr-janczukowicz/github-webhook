package io.github.piotr_janczukowicz.github.webhook.project;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMilestoneState;
import java.time.Instant;

final class ProjectCatalogFixtures {

    private ProjectCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookProject webhookProject() {
        return GitHubWebhookProjectBuilder.builder()
                .body("body")
                .columnsUrl("columns_url")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .creator(CommonCatalogFixtures.webhookUser())
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .name("name")
                .nodeId("node_id")
                .number(1)
                .ownerUrl("owner_url")
                .state(GitHubWebhookMilestoneState.OPEN)
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .build();
    }

    static GitHubWebhookProjectClosedEvent webhookProjectClosedEvent() {
        return GitHubWebhookProjectClosedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .project(webhookProject())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookProjectCreatedEvent webhookProjectCreatedEvent() {
        return GitHubWebhookProjectCreatedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .project(webhookProject())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookProjectDeletedEvent webhookProjectDeletedEvent() {
        return GitHubWebhookProjectDeletedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .project(webhookProject())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookProjectEditedChanges webhookProjectEditedChanges() {
        return GitHubWebhookProjectEditedChangesBuilder.builder()
                .body(CommonCatalogFixtures.webhookIssuesEditedChangesBody())
                .name(CommonCatalogFixtures.webhookIssuesEditedChangesBody())
                .build();
    }

    static GitHubWebhookProjectEditedEvent webhookProjectEditedEvent() {
        return GitHubWebhookProjectEditedEventBuilder.builder()
                .changes(webhookProjectEditedChanges())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .project(webhookProject())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookProjectReopenedEvent webhookProjectReopenedEvent() {
        return GitHubWebhookProjectReopenedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .project(webhookProject())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }
}
