package io.github.piotr_janczukowicz.github.webhook.sponsorship;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import java.time.Instant;

final class SponsorshipCatalogFixtures {

    private SponsorshipCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookSponsorshipCancelledEvent webhookSponsorshipCancelledEvent() {
        return GitHubWebhookSponsorshipCancelledEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .sponsorship(webhookSponsorshipEditedSponsorship())
                .build();
    }

    static GitHubWebhookSponsorshipCreatedEvent webhookSponsorshipCreatedEvent() {
        return GitHubWebhookSponsorshipCreatedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .sponsorship(webhookSponsorshipEditedSponsorship())
                .build();
    }

    static GitHubWebhookSponsorshipEditedChanges webhookSponsorshipEditedChanges() {
        return GitHubWebhookSponsorshipEditedChangesBuilder.builder()
                .privacyLevel(CommonCatalogFixtures.webhookIssuesEditedChangesBody())
                .build();
    }

    static GitHubWebhookSponsorshipEditedEvent webhookSponsorshipEditedEvent() {
        return GitHubWebhookSponsorshipEditedEventBuilder.builder()
                .changes(webhookSponsorshipEditedChanges())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .sponsorship(webhookSponsorshipEditedSponsorship())
                .build();
    }

    static GitHubWebhookSponsorshipEditedSponsorship webhookSponsorshipEditedSponsorship() {
        return GitHubWebhookSponsorshipEditedSponsorshipBuilder.builder()
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .maintainer(CommonCatalogFixtures.webhookDeploymentReviewApprovedApprover())
                .nodeId("node_id")
                .privacyLevel("privacy_level")
                .sponsor(CommonCatalogFixtures.webhookUser())
                .sponsorable(CommonCatalogFixtures.webhookUser())
                .tier(webhookSponsorshipTier())
                .build();
    }

    static GitHubWebhookSponsorshipPendingCancellationEvent webhookSponsorshipPendingCancellationEvent() {
        return GitHubWebhookSponsorshipPendingCancellationEventBuilder.builder()
                .effectiveDate(Instant.parse("2026-01-01T00:00:00Z"))
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .sponsorship(webhookSponsorshipEditedSponsorship())
                .build();
    }

    static GitHubWebhookSponsorshipPendingTierChangeEvent webhookSponsorshipPendingTierChangeEvent() {
        return GitHubWebhookSponsorshipPendingTierChangeEventBuilder.builder()
                .changes(webhookSponsorshipTierChangedChanges())
                .effectiveDate(Instant.parse("2026-01-01T00:00:00Z"))
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .sponsorship(webhookSponsorshipEditedSponsorship())
                .build();
    }

    static GitHubWebhookSponsorshipTier webhookSponsorshipTier() {
        return GitHubWebhookSponsorshipTierBuilder.builder()
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .description("description")
                .isCustomAmmount(true)
                .isCustomAmount(true)
                .isOneTime(true)
                .monthlyPriceInCents(1)
                .monthlyPriceInDollars(1)
                .name("name")
                .nodeId("node_id")
                .build();
    }

    static GitHubWebhookSponsorshipTierChangedChanges webhookSponsorshipTierChangedChanges() {
        return GitHubWebhookSponsorshipTierChangedChangesBuilder.builder()
                .tier(webhookSponsorshipTierChangedChangesTier())
                .build();
    }

    static GitHubWebhookSponsorshipTierChangedChangesTier webhookSponsorshipTierChangedChangesTier() {
        return GitHubWebhookSponsorshipTierChangedChangesTierBuilder.builder()
                .from(webhookSponsorshipTier())
                .build();
    }

    static GitHubWebhookSponsorshipTierChangedEvent webhookSponsorshipTierChangedEvent() {
        return GitHubWebhookSponsorshipTierChangedEventBuilder.builder()
                .changes(webhookSponsorshipTierChangedChanges())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .sponsorship(webhookSponsorshipEditedSponsorship())
                .build();
    }
}
