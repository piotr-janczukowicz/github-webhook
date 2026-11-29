package io.github.piotr_janczukowicz.github.webhook.issuedependencies;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;

final class IssueDependenciesCatalogFixtures {

    private IssueDependenciesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookIssueDependenciesBlockedByAddedEvent webhookIssueDependenciesBlockedByAddedEvent() {
        return GitHubWebhookIssueDependenciesBlockedByAddedEventBuilder.builder()
                .blockedIssueId(3_000_000_000L)
                .blockedIssue(CommonCatalogFixtures.webhookIssue())
                .blockingIssueId(3_000_000_000L)
                .blockingIssue(CommonCatalogFixtures.webhookIssue())
                .blockingIssueRepo(CommonCatalogFixtures.webhookRepository())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookIssueDependenciesBlockedByRemovedEvent webhookIssueDependenciesBlockedByRemovedEvent() {
        return GitHubWebhookIssueDependenciesBlockedByRemovedEventBuilder.builder()
                .blockedIssueId(3_000_000_000L)
                .blockedIssue(CommonCatalogFixtures.webhookIssue())
                .blockingIssueId(3_000_000_000L)
                .blockingIssue(CommonCatalogFixtures.webhookIssue())
                .blockingIssueRepo(CommonCatalogFixtures.webhookRepository())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookIssueDependenciesBlockingAddedEvent webhookIssueDependenciesBlockingAddedEvent() {
        return GitHubWebhookIssueDependenciesBlockingAddedEventBuilder.builder()
                .blockedIssueId(3_000_000_000L)
                .blockedIssue(CommonCatalogFixtures.webhookIssue())
                .blockedIssueRepo(CommonCatalogFixtures.webhookRepository())
                .blockingIssueId(3_000_000_000L)
                .blockingIssue(CommonCatalogFixtures.webhookIssue())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookIssueDependenciesBlockingRemovedEvent webhookIssueDependenciesBlockingRemovedEvent() {
        return GitHubWebhookIssueDependenciesBlockingRemovedEventBuilder.builder()
                .blockedIssueId(3_000_000_000L)
                .blockedIssue(CommonCatalogFixtures.webhookIssue())
                .blockedIssueRepo(CommonCatalogFixtures.webhookRepository())
                .blockingIssueId(3_000_000_000L)
                .blockingIssue(CommonCatalogFixtures.webhookIssue())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }
}
