package io.github.piotr_janczukowicz.github.webhook.marketplacepurchase;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class MarketplacePurchaseCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMarketplacePurchaseIsCopied() {
        final GitHubWebhookMarketplacePurchase fixture =
                MarketplacePurchaseCatalogFixtures.webhookMarketplacePurchase();

        assertThat(GitHubWebhookMarketplacePurchaseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMarketplacePurchaseAccountIsCopied() {
        final GitHubWebhookMarketplacePurchaseAccount fixture =
                MarketplacePurchaseCatalogFixtures.webhookMarketplacePurchaseAccount();

        assertThat(GitHubWebhookMarketplacePurchaseAccountBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMarketplacePurchaseCancelledEventIsCopied() {
        final GitHubWebhookMarketplacePurchaseCancelledEvent fixture =
                MarketplacePurchaseCatalogFixtures.webhookMarketplacePurchaseCancelledEvent();

        assertThat(GitHubWebhookMarketplacePurchaseCancelledEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMarketplacePurchaseCancelledPreviousMarketplacePurchaseIsCopied() {
        final GitHubWebhookMarketplacePurchaseCancelledPreviousMarketplacePurchase fixture =
                MarketplacePurchaseCatalogFixtures.webhookMarketplacePurchaseCancelledPreviousMarketplacePurchase();

        assertThat(GitHubWebhookMarketplacePurchaseCancelledPreviousMarketplacePurchaseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMarketplacePurchaseChangedEventIsCopied() {
        final GitHubWebhookMarketplacePurchaseChangedEvent fixture =
                MarketplacePurchaseCatalogFixtures.webhookMarketplacePurchaseChangedEvent();

        assertThat(GitHubWebhookMarketplacePurchaseChangedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMarketplacePurchaseChangedPreviousMarketplacePurchaseIsCopied() {
        final GitHubWebhookMarketplacePurchaseChangedPreviousMarketplacePurchase fixture =
                MarketplacePurchaseCatalogFixtures.webhookMarketplacePurchaseChangedPreviousMarketplacePurchase();

        assertThat(GitHubWebhookMarketplacePurchaseChangedPreviousMarketplacePurchaseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMarketplacePurchasePendingChangeCancelledEventIsCopied() {
        final GitHubWebhookMarketplacePurchasePendingChangeCancelledEvent fixture =
                MarketplacePurchaseCatalogFixtures.webhookMarketplacePurchasePendingChangeCancelledEvent();

        assertThat(GitHubWebhookMarketplacePurchasePendingChangeCancelledEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMarketplacePurchasePendingChangeEventIsCopied() {
        final GitHubWebhookMarketplacePurchasePendingChangeEvent fixture =
                MarketplacePurchaseCatalogFixtures.webhookMarketplacePurchasePendingChangeEvent();

        assertThat(GitHubWebhookMarketplacePurchasePendingChangeEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMarketplacePurchasePlanIsCopied() {
        final GitHubWebhookMarketplacePurchasePlan fixture =
                MarketplacePurchaseCatalogFixtures.webhookMarketplacePurchasePlan();

        assertThat(GitHubWebhookMarketplacePurchasePlanBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMarketplacePurchasePurchasedEventIsCopied() {
        final GitHubWebhookMarketplacePurchasePurchasedEvent fixture =
                MarketplacePurchaseCatalogFixtures.webhookMarketplacePurchasePurchasedEvent();

        assertThat(GitHubWebhookMarketplacePurchasePurchasedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
