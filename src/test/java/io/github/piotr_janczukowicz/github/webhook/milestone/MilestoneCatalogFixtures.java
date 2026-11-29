package io.github.piotr_janczukowicz.github.webhook.milestone;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMilestoneState;
import java.time.Instant;

final class MilestoneCatalogFixtures {

    private MilestoneCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookMilestoneClosedEvent webhookMilestoneClosedEvent() {
        return GitHubWebhookMilestoneClosedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .milestone(CommonCatalogFixtures.webhookMilestone())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookMilestoneCreatedEvent webhookMilestoneCreatedEvent() {
        return GitHubWebhookMilestoneCreatedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .milestone(webhookMilestoneOpenedMilestone())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookMilestoneDeletedEvent webhookMilestoneDeletedEvent() {
        return GitHubWebhookMilestoneDeletedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .milestone(CommonCatalogFixtures.webhookMilestone())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookMilestoneEditedChanges webhookMilestoneEditedChanges() {
        return GitHubWebhookMilestoneEditedChangesBuilder.builder()
                .description(CommonCatalogFixtures.webhookIssuesEditedChangesBody())
                .dueOn(CommonCatalogFixtures.webhookIssuesEditedChangesBody())
                .title(CommonCatalogFixtures.webhookIssuesEditedChangesBody())
                .build();
    }

    static GitHubWebhookMilestoneEditedEvent webhookMilestoneEditedEvent() {
        return GitHubWebhookMilestoneEditedEventBuilder.builder()
                .changes(webhookMilestoneEditedChanges())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .milestone(CommonCatalogFixtures.webhookMilestone())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookMilestoneOpenedEvent webhookMilestoneOpenedEvent() {
        return GitHubWebhookMilestoneOpenedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .milestone(webhookMilestoneOpenedMilestone())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookMilestoneOpenedMilestone webhookMilestoneOpenedMilestone() {
        return GitHubWebhookMilestoneOpenedMilestoneBuilder.builder()
                .closedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .closedIssues(1)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .creator(CommonCatalogFixtures.webhookUser())
                .description("description")
                .dueOn(Instant.parse("2026-01-01T00:00:00Z"))
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .labelsUrl("labels_url")
                .nodeId("node_id")
                .number(1)
                .openIssues(1)
                .state(GitHubWebhookMilestoneState.OPEN)
                .title("title")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .build();
    }
}
