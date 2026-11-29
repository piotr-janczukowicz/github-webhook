package io.github.piotr_janczukowicz.github.webhook.projectsv2;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMilestoneState;
import java.time.Instant;

final class ProjectsV2CatalogFixtures {

    private ProjectsV2CatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookProjectsV2ClosedEvent webhookProjectsV2ClosedEvent() {
        return GitHubWebhookProjectsV2ClosedEventBuilder.builder()
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .projectsV2(webhookProjectsV2Project())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookProjectsV2CreatedEvent webhookProjectsV2CreatedEvent() {
        return GitHubWebhookProjectsV2CreatedEventBuilder.builder()
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .projectsV2(webhookProjectsV2Project())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookProjectsV2DeletedEvent webhookProjectsV2DeletedEvent() {
        return GitHubWebhookProjectsV2DeletedEventBuilder.builder()
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .projectsV2(webhookProjectsV2Project())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookProjectsV2EditedChanges webhookProjectsV2EditedChanges() {
        return GitHubWebhookProjectsV2EditedChangesBuilder.builder()
                .description(CommonCatalogFixtures.webhookMemberEditedChangesPermission())
                .publicValue(webhookProjectsV2EditedChangesPublic())
                .shortDescription(CommonCatalogFixtures.webhookMemberEditedChangesPermission())
                .title(CommonCatalogFixtures.webhookMemberEditedChangesPermission())
                .build();
    }

    static GitHubWebhookProjectsV2EditedChangesPublic webhookProjectsV2EditedChangesPublic() {
        return GitHubWebhookProjectsV2EditedChangesPublicBuilder.builder()
                .from(true)
                .to(true)
                .build();
    }

    static GitHubWebhookProjectsV2EditedEvent webhookProjectsV2EditedEvent() {
        return GitHubWebhookProjectsV2EditedEventBuilder.builder()
                .changes(webhookProjectsV2EditedChanges())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .projectsV2(webhookProjectsV2Project())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookProjectsV2Project webhookProjectsV2Project() {
        return GitHubWebhookProjectsV2ProjectBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("node_id")
                .owner(CommonCatalogFixtures.webhookSimpleUser())
                .creator(CommonCatalogFixtures.webhookSimpleUser())
                .title("title")
                .description("description")
                .publicValue(true)
                .closedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .number(1)
                .shortDescription("short_description")
                .deletedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .deletedBy(CommonCatalogFixtures.webhookSimpleUser())
                .state(GitHubWebhookMilestoneState.OPEN)
                .latestStatusUpdate(CommonCatalogFixtures.webhookProjectsV2StatusUpdate())
                .isTemplate(true)
                .build();
    }

    static GitHubWebhookProjectsV2ReopenedEvent webhookProjectsV2ReopenedEvent() {
        return GitHubWebhookProjectsV2ReopenedEventBuilder.builder()
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .projectsV2(webhookProjectsV2Project())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }
}
