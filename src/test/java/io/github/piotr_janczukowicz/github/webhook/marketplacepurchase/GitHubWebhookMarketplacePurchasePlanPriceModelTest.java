package io.github.piotr_janczukowicz.github.webhook.marketplacepurchase;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookMarketplacePurchasePlanPriceModelTest
        extends AbstractOpenStringEnumTest<GitHubWebhookMarketplacePurchasePlanPriceModel> {

    GitHubWebhookMarketplacePurchasePlanPriceModelTest() {
        super(
                GitHubWebhookMarketplacePurchasePlanPriceModel.class,
                GitHubWebhookMarketplacePurchasePlanPriceModel::of,
                GitHubWebhookMarketplacePurchasePlanPriceModel::value,
                "unknown-value",
                GitHubWebhookMarketplacePurchasePlanPriceModel.UNRECOGNIZED);
    }
}
