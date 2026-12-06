package io.github.piotr_janczukowicz.github.webhook.marketplacepurchase;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubWebhookMarketplacePurchaseBuilder {

    private GitHubWebhookMarketplacePurchaseAccount account;
    private String billingCycle;
    private Instant freeTrialEndsOn;
    private Instant nextBillingDate;
    private boolean onFreeTrial;
    private GitHubWebhookMarketplacePurchasePlan plan;
    private int unitCount;

    private GitHubWebhookMarketplacePurchaseBuilder() {}

    public static GitHubWebhookMarketplacePurchaseBuilder builder() {
        return new GitHubWebhookMarketplacePurchaseBuilder();
    }

    public static GitHubWebhookMarketplacePurchaseBuilder builder(final GitHubWebhookMarketplacePurchase from) {
        return new GitHubWebhookMarketplacePurchaseBuilder()
                .account(from.account())
                .billingCycle(from.billingCycle())
                .freeTrialEndsOn(from.freeTrialEndsOn())
                .nextBillingDate(from.nextBillingDate())
                .onFreeTrial(from.onFreeTrial())
                .plan(from.plan())
                .unitCount(from.unitCount());
    }

    public GitHubWebhookMarketplacePurchaseBuilder account(final GitHubWebhookMarketplacePurchaseAccount account) {
        this.account = account;
        return this;
    }

    public GitHubWebhookMarketplacePurchaseBuilder billingCycle(final String billingCycle) {
        this.billingCycle = billingCycle;
        return this;
    }

    public GitHubWebhookMarketplacePurchaseBuilder freeTrialEndsOn(final Instant freeTrialEndsOn) {
        this.freeTrialEndsOn = freeTrialEndsOn;
        return this;
    }

    public GitHubWebhookMarketplacePurchaseBuilder nextBillingDate(final Instant nextBillingDate) {
        this.nextBillingDate = nextBillingDate;
        return this;
    }

    public GitHubWebhookMarketplacePurchaseBuilder onFreeTrial(final boolean onFreeTrial) {
        this.onFreeTrial = onFreeTrial;
        return this;
    }

    public GitHubWebhookMarketplacePurchaseBuilder plan(final GitHubWebhookMarketplacePurchasePlan plan) {
        this.plan = plan;
        return this;
    }

    public GitHubWebhookMarketplacePurchaseBuilder unitCount(final int unitCount) {
        this.unitCount = unitCount;
        return this;
    }

    public GitHubWebhookMarketplacePurchase build() {
        return new GitHubWebhookMarketplacePurchase(account, billingCycle, freeTrialEndsOn, nextBillingDate, onFreeTrial, plan, unitCount);
    }
}
