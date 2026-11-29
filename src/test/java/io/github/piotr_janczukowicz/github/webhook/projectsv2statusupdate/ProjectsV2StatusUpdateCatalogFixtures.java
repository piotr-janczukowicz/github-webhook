package io.github.piotr_janczukowicz.github.webhook.projectsv2statusupdate;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookProjectsV2StatusUpdateStatus;
import java.time.LocalDate;

final class ProjectsV2StatusUpdateCatalogFixtures {

    private ProjectsV2StatusUpdateCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookProjectsV2StatusUpdateCreatedEvent webhookProjectsV2StatusUpdateCreatedEvent() {
        return GitHubWebhookProjectsV2StatusUpdateCreatedEventBuilder.builder()
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .projectsV2StatusUpdate(CommonCatalogFixtures.webhookProjectsV2StatusUpdate())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookProjectsV2StatusUpdateDeletedEvent webhookProjectsV2StatusUpdateDeletedEvent() {
        return GitHubWebhookProjectsV2StatusUpdateDeletedEventBuilder.builder()
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .projectsV2StatusUpdate(CommonCatalogFixtures.webhookProjectsV2StatusUpdate())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookProjectsV2StatusUpdateEditedChanges webhookProjectsV2StatusUpdateEditedChanges() {
        return GitHubWebhookProjectsV2StatusUpdateEditedChangesBuilder.builder()
                .body(CommonCatalogFixtures.webhookMemberEditedChangesPermission())
                .status(webhookProjectsV2StatusUpdateEditedChangesStatus())
                .startDate(webhookProjectsV2StatusUpdateEditedChangesStartDate())
                .targetDate(webhookProjectsV2StatusUpdateEditedChangesStartDate())
                .build();
    }

    static GitHubWebhookProjectsV2StatusUpdateEditedChangesStartDate
            webhookProjectsV2StatusUpdateEditedChangesStartDate() {
        return GitHubWebhookProjectsV2StatusUpdateEditedChangesStartDateBuilder.builder()
                .from(LocalDate.parse("2026-01-01"))
                .to(LocalDate.parse("2026-01-01"))
                .build();
    }

    static GitHubWebhookProjectsV2StatusUpdateEditedChangesStatus webhookProjectsV2StatusUpdateEditedChangesStatus() {
        return GitHubWebhookProjectsV2StatusUpdateEditedChangesStatusBuilder.builder()
                .from(GitHubWebhookProjectsV2StatusUpdateStatus.INACTIVE)
                .to(GitHubWebhookProjectsV2StatusUpdateStatus.INACTIVE)
                .build();
    }

    static GitHubWebhookProjectsV2StatusUpdateEditedEvent webhookProjectsV2StatusUpdateEditedEvent() {
        return GitHubWebhookProjectsV2StatusUpdateEditedEventBuilder.builder()
                .changes(webhookProjectsV2StatusUpdateEditedChanges())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .projectsV2StatusUpdate(CommonCatalogFixtures.webhookProjectsV2StatusUpdate())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }
}
