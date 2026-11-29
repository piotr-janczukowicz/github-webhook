package io.github.piotr_janczukowicz.github.webhook.subissues;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;

final class SubIssuesCatalogFixtures {

    private SubIssuesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookSubIssuesParentIssueAddedEvent webhookSubIssuesParentIssueAddedEvent() {
        return GitHubWebhookSubIssuesParentIssueAddedEventBuilder.builder()
                .parentIssueId(3_000_000_000L)
                .parentIssue(CommonCatalogFixtures.webhookIssue())
                .parentIssueRepo(CommonCatalogFixtures.webhookRepository())
                .subIssueId(3_000_000_000L)
                .subIssue(CommonCatalogFixtures.webhookIssue())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookSubIssuesParentIssueRemovedEvent webhookSubIssuesParentIssueRemovedEvent() {
        return GitHubWebhookSubIssuesParentIssueRemovedEventBuilder.builder()
                .parentIssueId(3_000_000_000L)
                .parentIssue(CommonCatalogFixtures.webhookIssue())
                .parentIssueRepo(CommonCatalogFixtures.webhookRepository())
                .subIssueId(3_000_000_000L)
                .subIssue(CommonCatalogFixtures.webhookIssue())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookSubIssuesSubIssueAddedEvent webhookSubIssuesSubIssueAddedEvent() {
        return GitHubWebhookSubIssuesSubIssueAddedEventBuilder.builder()
                .subIssueId(3_000_000_000L)
                .subIssue(CommonCatalogFixtures.webhookIssue())
                .subIssueRepo(CommonCatalogFixtures.webhookRepository())
                .parentIssueId(3_000_000_000L)
                .parentIssue(CommonCatalogFixtures.webhookIssue())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookSubIssuesSubIssueRemovedEvent webhookSubIssuesSubIssueRemovedEvent() {
        return GitHubWebhookSubIssuesSubIssueRemovedEventBuilder.builder()
                .subIssueId(3_000_000_000L)
                .subIssue(CommonCatalogFixtures.webhookIssue())
                .subIssueRepo(CommonCatalogFixtures.webhookRepository())
                .parentIssueId(3_000_000_000L)
                .parentIssue(CommonCatalogFixtures.webhookIssue())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }
}
