package io.github.piotr_janczukowicz.github.webhook.marketplacepurchase;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import java.time.Instant;
import java.util.List;

final class MarketplacePurchaseCatalogFixtures {

    private MarketplacePurchaseCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookMarketplacePurchase webhookMarketplacePurchase() {
        return GitHubWebhookMarketplacePurchaseBuilder.builder()
                .account(webhookMarketplacePurchaseAccount())
                .billingCycle("billing_cycle")
                .freeTrialEndsOn(Instant.parse("2026-01-01T00:00:00Z"))
                .nextBillingDate(Instant.parse("2026-01-01T00:00:00Z"))
                .onFreeTrial(true)
                .plan(webhookMarketplacePurchasePlan())
                .unitCount(1)
                .build();
    }

    static GitHubWebhookMarketplacePurchaseAccount webhookMarketplacePurchaseAccount() {
        return GitHubWebhookMarketplacePurchaseAccountBuilder.builder()
                .id(3_000_000_000L)
                .login("login")
                .nodeId("node_id")
                .organizationBillingEmail("organization_billing_email")
                .type("type")
                .build();
    }

    static GitHubWebhookMarketplacePurchaseCancelledEvent webhookMarketplacePurchaseCancelledEvent() {
        return GitHubWebhookMarketplacePurchaseCancelledEventBuilder.builder()
                .effectiveDate(Instant.parse("2026-01-01T00:00:00Z"))
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .marketplacePurchase(webhookMarketplacePurchase())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .previousMarketplacePurchase(webhookMarketplacePurchaseCancelledPreviousMarketplacePurchase())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookMarketplacePurchaseCancelledPreviousMarketplacePurchase
            webhookMarketplacePurchaseCancelledPreviousMarketplacePurchase() {
        return GitHubWebhookMarketplacePurchaseCancelledPreviousMarketplacePurchaseBuilder.builder()
                .account(webhookMarketplacePurchaseAccount())
                .billingCycle("billing_cycle")
                .nextBillingDate(Instant.parse("2026-01-01T00:00:00Z"))
                .onFreeTrial(true)
                .plan(webhookMarketplacePurchasePlan())
                .unitCount(1)
                .build();
    }

    static GitHubWebhookMarketplacePurchaseChangedEvent webhookMarketplacePurchaseChangedEvent() {
        return GitHubWebhookMarketplacePurchaseChangedEventBuilder.builder()
                .effectiveDate(Instant.parse("2026-01-01T00:00:00Z"))
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .marketplacePurchase(webhookMarketplacePurchase())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .previousMarketplacePurchase(webhookMarketplacePurchaseChangedPreviousMarketplacePurchase())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookMarketplacePurchaseChangedPreviousMarketplacePurchase
            webhookMarketplacePurchaseChangedPreviousMarketplacePurchase() {
        return GitHubWebhookMarketplacePurchaseChangedPreviousMarketplacePurchaseBuilder.builder()
                .account(webhookMarketplacePurchaseAccount())
                .billingCycle("billing_cycle")
                .freeTrialEndsOn(Instant.parse("2026-01-01T00:00:00Z"))
                .nextBillingDate(Instant.parse("2026-01-01T00:00:00Z"))
                .onFreeTrial(true)
                .plan(webhookMarketplacePurchasePlan())
                .unitCount(1)
                .build();
    }

    static GitHubWebhookMarketplacePurchasePendingChangeCancelledEvent
            webhookMarketplacePurchasePendingChangeCancelledEvent() {
        return GitHubWebhookMarketplacePurchasePendingChangeCancelledEventBuilder.builder()
                .effectiveDate(Instant.parse("2026-01-01T00:00:00Z"))
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .marketplacePurchase(webhookMarketplacePurchaseCancelledPreviousMarketplacePurchase())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .previousMarketplacePurchase(webhookMarketplacePurchaseCancelledPreviousMarketplacePurchase())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookMarketplacePurchasePendingChangeEvent webhookMarketplacePurchasePendingChangeEvent() {
        return GitHubWebhookMarketplacePurchasePendingChangeEventBuilder.builder()
                .effectiveDate(Instant.parse("2026-01-01T00:00:00Z"))
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .marketplacePurchase(webhookMarketplacePurchase())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .previousMarketplacePurchase(webhookMarketplacePurchase())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookMarketplacePurchasePlan webhookMarketplacePurchasePlan() {
        return GitHubWebhookMarketplacePurchasePlanBuilder.builder()
                .bullets(List.of("bullet"))
                .description("description")
                .hasFreeTrial(true)
                .id(3_000_000_000L)
                .monthlyPriceInCents(1)
                .name("name")
                .priceModel(GitHubWebhookMarketplacePurchasePlanPriceModel.FREE)
                .unitName("unit_name")
                .yearlyPriceInCents(1)
                .build();
    }

    static GitHubWebhookMarketplacePurchasePurchasedEvent webhookMarketplacePurchasePurchasedEvent() {
        return GitHubWebhookMarketplacePurchasePurchasedEventBuilder.builder()
                .effectiveDate(Instant.parse("2026-01-01T00:00:00Z"))
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .marketplacePurchase(webhookMarketplacePurchase())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .previousMarketplacePurchase(webhookMarketplacePurchaseCancelledPreviousMarketplacePurchase())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }
}
