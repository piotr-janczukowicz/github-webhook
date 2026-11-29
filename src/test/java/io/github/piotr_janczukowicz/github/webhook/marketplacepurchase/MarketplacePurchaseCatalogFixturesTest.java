package io.github.piotr_janczukowicz.github.webhook.marketplacepurchase;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class MarketplacePurchaseCatalogFixturesTest {

    @Test
    void webhookMarketplacePurchase_shouldEqualItsBuilderCopy() {
        final GitHubWebhookMarketplacePurchase fixture =
                MarketplacePurchaseCatalogFixtures.webhookMarketplacePurchase();

        assertThat(GitHubWebhookMarketplacePurchaseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookMarketplacePurchaseAccount_shouldEqualItsBuilderCopy() {
        final GitHubWebhookMarketplacePurchaseAccount fixture =
                MarketplacePurchaseCatalogFixtures.webhookMarketplacePurchaseAccount();

        assertThat(GitHubWebhookMarketplacePurchaseAccountBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookMarketplacePurchaseCancelledEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookMarketplacePurchaseCancelledEvent fixture =
                MarketplacePurchaseCatalogFixtures.webhookMarketplacePurchaseCancelledEvent();

        assertThat(GitHubWebhookMarketplacePurchaseCancelledEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookMarketplacePurchaseCancelledPreviousMarketplacePurchase_shouldEqualItsBuilderCopy() {
        final GitHubWebhookMarketplacePurchaseCancelledPreviousMarketplacePurchase fixture =
                MarketplacePurchaseCatalogFixtures.webhookMarketplacePurchaseCancelledPreviousMarketplacePurchase();

        assertThat(GitHubWebhookMarketplacePurchaseCancelledPreviousMarketplacePurchaseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookMarketplacePurchaseChangedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookMarketplacePurchaseChangedEvent fixture =
                MarketplacePurchaseCatalogFixtures.webhookMarketplacePurchaseChangedEvent();

        assertThat(GitHubWebhookMarketplacePurchaseChangedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookMarketplacePurchaseChangedPreviousMarketplacePurchase_shouldEqualItsBuilderCopy() {
        final GitHubWebhookMarketplacePurchaseChangedPreviousMarketplacePurchase fixture =
                MarketplacePurchaseCatalogFixtures.webhookMarketplacePurchaseChangedPreviousMarketplacePurchase();

        assertThat(GitHubWebhookMarketplacePurchaseChangedPreviousMarketplacePurchaseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookMarketplacePurchasePendingChangeCancelledEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookMarketplacePurchasePendingChangeCancelledEvent fixture =
                MarketplacePurchaseCatalogFixtures.webhookMarketplacePurchasePendingChangeCancelledEvent();

        assertThat(GitHubWebhookMarketplacePurchasePendingChangeCancelledEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookMarketplacePurchasePendingChangeEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookMarketplacePurchasePendingChangeEvent fixture =
                MarketplacePurchaseCatalogFixtures.webhookMarketplacePurchasePendingChangeEvent();

        assertThat(GitHubWebhookMarketplacePurchasePendingChangeEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookMarketplacePurchasePlan_shouldEqualItsBuilderCopy() {
        final GitHubWebhookMarketplacePurchasePlan fixture =
                MarketplacePurchaseCatalogFixtures.webhookMarketplacePurchasePlan();

        assertThat(GitHubWebhookMarketplacePurchasePlanBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookMarketplacePurchasePurchasedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookMarketplacePurchasePurchasedEvent fixture =
                MarketplacePurchaseCatalogFixtures.webhookMarketplacePurchasePurchasedEvent();

        assertThat(GitHubWebhookMarketplacePurchasePurchasedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
