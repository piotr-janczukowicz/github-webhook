package io.github.piotr_janczukowicz.github.webhook.label;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import java.time.Instant;

final class LabelCatalogFixtures {

    private LabelCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookArchivedLabel webhookArchivedLabel() {
        return GitHubWebhookArchivedLabelBuilder.builder()
                .color("color")
                .defaultValue(true)
                .description("description")
                .archivedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .archivedBy(CommonCatalogFixtures.webhookSimpleUser())
                .id(3_000_000_000L)
                .name("name")
                .nodeId("node_id")
                .url("url")
                .build();
    }

    static GitHubWebhookLabelArchivedEvent webhookLabelArchivedEvent() {
        return GitHubWebhookLabelArchivedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .label(webhookArchivedLabel())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookLabelCreatedEvent webhookLabelCreatedEvent() {
        return GitHubWebhookLabelCreatedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .label(CommonCatalogFixtures.webhookPullRequestLabeledLabel())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookLabelDeletedEvent webhookLabelDeletedEvent() {
        return GitHubWebhookLabelDeletedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .label(CommonCatalogFixtures.webhookPullRequestLabeledLabel())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookLabelEditedChanges webhookLabelEditedChanges() {
        return GitHubWebhookLabelEditedChangesBuilder.builder()
                .color(CommonCatalogFixtures.webhookIssuesEditedChangesBody())
                .description(CommonCatalogFixtures.webhookIssuesEditedChangesBody())
                .name(CommonCatalogFixtures.webhookIssuesEditedChangesBody())
                .build();
    }

    static GitHubWebhookLabelEditedEvent webhookLabelEditedEvent() {
        return GitHubWebhookLabelEditedEventBuilder.builder()
                .changes(webhookLabelEditedChanges())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .label(CommonCatalogFixtures.webhookPullRequestLabeledLabel())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookLabelUnarchivedEvent webhookLabelUnarchivedEvent() {
        return GitHubWebhookLabelUnarchivedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .label(CommonCatalogFixtures.webhookPullRequestLabeledLabel())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }
}
