package io.github.piotr_janczukowicz.github.webhook.marketplacepurchase;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubWebhookMarketplacePurchaseCancelledPreviousMarketplacePurchaseBuilder {

    private GitHubWebhookMarketplacePurchaseAccount account;
    private String billingCycle;
    private Instant nextBillingDate;
    private boolean onFreeTrial;
    private GitHubWebhookMarketplacePurchasePlan plan;
    private int unitCount;

    private GitHubWebhookMarketplacePurchaseCancelledPreviousMarketplacePurchaseBuilder() {}

    public static GitHubWebhookMarketplacePurchaseCancelledPreviousMarketplacePurchaseBuilder builder() {
        return new GitHubWebhookMarketplacePurchaseCancelledPreviousMarketplacePurchaseBuilder();
    }

    public static GitHubWebhookMarketplacePurchaseCancelledPreviousMarketplacePurchaseBuilder builder(final GitHubWebhookMarketplacePurchaseCancelledPreviousMarketplacePurchase from) {
        return new GitHubWebhookMarketplacePurchaseCancelledPreviousMarketplacePurchaseBuilder()
                .account(from.account())
                .billingCycle(from.billingCycle())
                .nextBillingDate(from.nextBillingDate())
                .onFreeTrial(from.onFreeTrial())
                .plan(from.plan())
                .unitCount(from.unitCount());
    }

    public GitHubWebhookMarketplacePurchaseCancelledPreviousMarketplacePurchaseBuilder account(final GitHubWebhookMarketplacePurchaseAccount account) {
        this.account = account;
        return this;
    }

    public GitHubWebhookMarketplacePurchaseCancelledPreviousMarketplacePurchaseBuilder billingCycle(final String billingCycle) {
        this.billingCycle = billingCycle;
        return this;
    }

    public GitHubWebhookMarketplacePurchaseCancelledPreviousMarketplacePurchaseBuilder nextBillingDate(final Instant nextBillingDate) {
        this.nextBillingDate = nextBillingDate;
        return this;
    }

    public GitHubWebhookMarketplacePurchaseCancelledPreviousMarketplacePurchaseBuilder onFreeTrial(final boolean onFreeTrial) {
        this.onFreeTrial = onFreeTrial;
        return this;
    }

    public GitHubWebhookMarketplacePurchaseCancelledPreviousMarketplacePurchaseBuilder plan(final GitHubWebhookMarketplacePurchasePlan plan) {
        this.plan = plan;
        return this;
    }

    public GitHubWebhookMarketplacePurchaseCancelledPreviousMarketplacePurchaseBuilder unitCount(final int unitCount) {
        this.unitCount = unitCount;
        return this;
    }

    public GitHubWebhookMarketplacePurchaseCancelledPreviousMarketplacePurchase build() {
        return new GitHubWebhookMarketplacePurchaseCancelledPreviousMarketplacePurchase(account, billingCycle, nextBillingDate, onFreeTrial, plan, unitCount);
    }
}
