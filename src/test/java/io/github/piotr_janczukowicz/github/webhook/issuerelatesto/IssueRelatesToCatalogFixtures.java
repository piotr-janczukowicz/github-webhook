package io.github.piotr_janczukowicz.github.webhook.issuerelatesto;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;

final class IssueRelatesToCatalogFixtures {

    private IssueRelatesToCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookIssueRelatesToRelatesToAddedEvent webhookIssueRelatesToRelatesToAddedEvent() {
        return GitHubWebhookIssueRelatesToRelatesToAddedEventBuilder.builder()
                .issueId(3_000_000_000L)
                .issue(CommonCatalogFixtures.webhookIssue())
                .relatedIssueId(3_000_000_000L)
                .relatedIssue(CommonCatalogFixtures.webhookIssue())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookIssueRelatesToRelatesToRemovedEvent webhookIssueRelatesToRelatesToRemovedEvent() {
        return GitHubWebhookIssueRelatesToRelatesToRemovedEventBuilder.builder()
                .issueId(3_000_000_000L)
                .issue(CommonCatalogFixtures.webhookIssue())
                .relatedIssueId(3_000_000_000L)
                .relatedIssue(CommonCatalogFixtures.webhookIssue())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }
}
