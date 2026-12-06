package io.github.piotr_janczukowicz.github.webhook.sponsorship;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class SponsorshipCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSponsorshipCancelledEventIsCopied() {
        final GitHubWebhookSponsorshipCancelledEvent fixture =
                SponsorshipCatalogFixtures.webhookSponsorshipCancelledEvent();

        assertThat(GitHubWebhookSponsorshipCancelledEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSponsorshipCreatedEventIsCopied() {
        final GitHubWebhookSponsorshipCreatedEvent fixture =
                SponsorshipCatalogFixtures.webhookSponsorshipCreatedEvent();

        assertThat(GitHubWebhookSponsorshipCreatedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSponsorshipEditedChangesIsCopied() {
        final GitHubWebhookSponsorshipEditedChanges fixture =
                SponsorshipCatalogFixtures.webhookSponsorshipEditedChanges();

        assertThat(GitHubWebhookSponsorshipEditedChangesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSponsorshipEditedEventIsCopied() {
        final GitHubWebhookSponsorshipEditedEvent fixture = SponsorshipCatalogFixtures.webhookSponsorshipEditedEvent();

        assertThat(GitHubWebhookSponsorshipEditedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSponsorshipEditedSponsorshipIsCopied() {
        final GitHubWebhookSponsorshipEditedSponsorship fixture =
                SponsorshipCatalogFixtures.webhookSponsorshipEditedSponsorship();

        assertThat(GitHubWebhookSponsorshipEditedSponsorshipBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSponsorshipPendingCancellationEventIsCopied() {
        final GitHubWebhookSponsorshipPendingCancellationEvent fixture =
                SponsorshipCatalogFixtures.webhookSponsorshipPendingCancellationEvent();

        assertThat(GitHubWebhookSponsorshipPendingCancellationEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSponsorshipPendingTierChangeEventIsCopied() {
        final GitHubWebhookSponsorshipPendingTierChangeEvent fixture =
                SponsorshipCatalogFixtures.webhookSponsorshipPendingTierChangeEvent();

        assertThat(GitHubWebhookSponsorshipPendingTierChangeEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSponsorshipTierIsCopied() {
        final GitHubWebhookSponsorshipTier fixture = SponsorshipCatalogFixtures.webhookSponsorshipTier();

        assertThat(GitHubWebhookSponsorshipTierBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSponsorshipTierChangedChangesIsCopied() {
        final GitHubWebhookSponsorshipTierChangedChanges fixture =
                SponsorshipCatalogFixtures.webhookSponsorshipTierChangedChanges();

        assertThat(GitHubWebhookSponsorshipTierChangedChangesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSponsorshipTierChangedChangesTierIsCopied() {
        final GitHubWebhookSponsorshipTierChangedChangesTier fixture =
                SponsorshipCatalogFixtures.webhookSponsorshipTierChangedChangesTier();

        assertThat(GitHubWebhookSponsorshipTierChangedChangesTierBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSponsorshipTierChangedEventIsCopied() {
        final GitHubWebhookSponsorshipTierChangedEvent fixture =
                SponsorshipCatalogFixtures.webhookSponsorshipTierChangedEvent();

        assertThat(GitHubWebhookSponsorshipTierChangedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
