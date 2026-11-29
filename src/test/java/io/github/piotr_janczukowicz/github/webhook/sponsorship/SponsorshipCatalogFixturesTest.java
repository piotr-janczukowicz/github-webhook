package io.github.piotr_janczukowicz.github.webhook.sponsorship;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class SponsorshipCatalogFixturesTest {

    @Test
    void webhookSponsorshipCancelledEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSponsorshipCancelledEvent fixture =
                SponsorshipCatalogFixtures.webhookSponsorshipCancelledEvent();

        assertThat(GitHubWebhookSponsorshipCancelledEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSponsorshipCreatedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSponsorshipCreatedEvent fixture =
                SponsorshipCatalogFixtures.webhookSponsorshipCreatedEvent();

        assertThat(GitHubWebhookSponsorshipCreatedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSponsorshipEditedChanges_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSponsorshipEditedChanges fixture =
                SponsorshipCatalogFixtures.webhookSponsorshipEditedChanges();

        assertThat(GitHubWebhookSponsorshipEditedChangesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSponsorshipEditedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSponsorshipEditedEvent fixture = SponsorshipCatalogFixtures.webhookSponsorshipEditedEvent();

        assertThat(GitHubWebhookSponsorshipEditedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSponsorshipEditedSponsorship_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSponsorshipEditedSponsorship fixture =
                SponsorshipCatalogFixtures.webhookSponsorshipEditedSponsorship();

        assertThat(GitHubWebhookSponsorshipEditedSponsorshipBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSponsorshipPendingCancellationEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSponsorshipPendingCancellationEvent fixture =
                SponsorshipCatalogFixtures.webhookSponsorshipPendingCancellationEvent();

        assertThat(GitHubWebhookSponsorshipPendingCancellationEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSponsorshipPendingTierChangeEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSponsorshipPendingTierChangeEvent fixture =
                SponsorshipCatalogFixtures.webhookSponsorshipPendingTierChangeEvent();

        assertThat(GitHubWebhookSponsorshipPendingTierChangeEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSponsorshipTier_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSponsorshipTier fixture = SponsorshipCatalogFixtures.webhookSponsorshipTier();

        assertThat(GitHubWebhookSponsorshipTierBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookSponsorshipTierChangedChanges_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSponsorshipTierChangedChanges fixture =
                SponsorshipCatalogFixtures.webhookSponsorshipTierChangedChanges();

        assertThat(GitHubWebhookSponsorshipTierChangedChangesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSponsorshipTierChangedChangesTier_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSponsorshipTierChangedChangesTier fixture =
                SponsorshipCatalogFixtures.webhookSponsorshipTierChangedChangesTier();

        assertThat(GitHubWebhookSponsorshipTierChangedChangesTierBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSponsorshipTierChangedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSponsorshipTierChangedEvent fixture =
                SponsorshipCatalogFixtures.webhookSponsorshipTierChangedEvent();

        assertThat(GitHubWebhookSponsorshipTierChangedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
